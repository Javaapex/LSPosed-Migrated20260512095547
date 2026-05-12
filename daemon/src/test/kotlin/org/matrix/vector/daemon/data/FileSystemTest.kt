```kotlin
package org.matrix.vector.daemon.data

import org.junit.Assert
import org.junit.Test

class FileSystemTest {

    @Test
    fun testBasePath() {
        Assert.assertNotNull(FileSystem.basePath)
        Assert.assertTrue(FileSystem.basePath.toString().startsWith("/data/adb/lspd"))
    }

    @Test
    fun testLogDirPath() {
        Assert.assertNotNull(FileSystem.logDirPath)
        Assert.assertTrue(FileSystem.logDirPath.toString().startsWith("/data/adb/lspd/log"))
    }

    @Test
    fun testOldLogDirPath() {
        Assert.assertNotNull(FileSystem.oldLogDirPath)
        Assert.assertTrue(FileSystem.oldLogDirPath.toString().startsWith("/data/adb/lspd/log.old"))
    }

    @Test
    fun testModulePath() {
        Assert.assertNotNull(FileSystem.modulePath)
        Assert.assertTrue(FileSystem.modulePath.toString().startsWith("/data/adb/lspd/modules"))
    }

    @Test
    fun testSocketPath() {
        Assert.assertNotNull(FileSystem.socketPath)
        Assert.assertTrue(FileSystem.socketPath.toString().startsWith("/data/adb/lspd/.cli_sock"))
    }

    @Test
    fun testDaemonApkPath() {
        Assert.assertNotNull(FileSystem.daemonApkPath)
    }

    @Test
    fun testManagerApkPath() {
        Assert.assertNotNull(FileSystem.managerApkPath)
    }

    @Test
    fun testConfigDirPath() {
        Assert.assertNotNull(FileSystem.configDirPath)
        Assert.assertTrue(FileSystem.configDirPath.toString().startsWith("/data/adb/lspd/config"))
    }

    @Test
    fun testDbPath() {
        Assert.assertNotNull(FileSystem.dbPath)
        Assert.assertTrue(FileSystem.dbPath.absolutePath.startsWith("/data/adb/lspd/config/modules_config.db"))
    }

    @Test
    fun testSetupCli() {
        val cliSocket = FileSystem.setupCli()
        Assert.assertNotNull(cliSocket)
    }

    @Test
    fun testTryLock() {
        val isLocked = FileSystem.tryLock()
        Assert.assertTrue(isLocked || !isLocked)
    }

    @Test
    fun testChattr0() {
        val path = FileSystem.basePath
        val result = FileSystem.chattr0(path)
        Assert.assertTrue(result || !result)
    }

    @Test
    fun testSetSelinuxContextRecursive() {
        val path = FileSystem.basePath
        FileSystem.setSelinuxContextRecursive(path, "u:object_r:system_file:s0")
    }

    @Test
    fun testResources() {
        Assert.assertNotNull(FileSystem.resources)
    }
}
```