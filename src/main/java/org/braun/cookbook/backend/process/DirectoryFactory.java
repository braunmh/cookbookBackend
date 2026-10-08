package org.braun.cookbook.backend.process;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.braun.cookbook.util.Configuration;

/**
 *
 * @author mbraun
 */
public class DirectoryFactory {
    private static final Logger LOG = LogManager.getLogger();
    private static final ReadWriteLock LOCK = new ReentrantReadWriteLock();
    private static final Lock READ_LOCK = LOCK.readLock();
    private static final Lock WRITE_LOCK = LOCK.writeLock();
    private final List<String> nodes;
    private int targetDirectoryLength;
    
    private static final DirectoryFactory instance = new DirectoryFactory();
    
    private DirectoryFactory() {
        nodes = new ArrayList<>();
    }
    
    public static DirectoryFactory getInstance() {
        return instance;
    }
    
    public void refresh() {
        try {
            WRITE_LOCK.lock();
            nodes.clear();
            String targetDirectory = Configuration.getInstance().getContentDirectory();
            targetDirectoryLength = targetDirectory.length() + 1;
            getDirectories(new File(targetDirectory), nodes);
            Collections.sort(nodes);
        } catch (Exception e) {
            LOG.error("Aquiring WriteLock failed", e);
        } finally {
            WRITE_LOCK.unlock();
        }
    }
    
    public List<String> getListByName(String name) {
        List<String> result = new ArrayList<>();
        try {
            READ_LOCK.lock();
            if (name == null || name.isEmpty()) {
                result.addAll(nodes);
            } else {
                name = name.toLowerCase();
                for (String n : nodes) {
                    if (n.toLowerCase().startsWith(name)) {
                        result.add(n);
                    }
                }
            }
        } catch (Exception e) {
            LOG.error("Aquiring ReadLock failed", e);
        } finally {
            READ_LOCK.unlock();
        }
        return result;
    }

    private void getDirectories(File directory, List<String> directories) {
        for (File file : directory.listFiles()) {
            if (file.isDirectory()) {
                directories.add(file.getAbsolutePath().substring(targetDirectoryLength));
                getDirectories(file, directories);
            }
        }
    }
}
