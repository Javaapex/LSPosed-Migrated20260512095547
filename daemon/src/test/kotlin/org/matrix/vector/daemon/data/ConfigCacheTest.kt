```kotlin
package org.matrix.vector.daemon.data

import org.junit.Assert
import org.junit.Test

class ConfigCacheTest {

    @Test
    fun `test ensureCacheReady when cache is not ready and package manager is alive`() {
        // Arrange
        ConfigCache.state = DaemonState(isCacheReady = false)
        val packageManager = object {
            fun asBinder() = object {
                fun isBinderAlive() = true
            }
        }
        ConfigCache.packageManager = packageManager

        // Act
        ConfigCache.ensureCacheReady()

        // Assert
        Assert.assertTrue(ConfigCache.state.isCacheReady)
    }

    @Test
    fun `test ensureCacheReady when cache is ready and package manager is alive`() {
        // Arrange
        ConfigCache.state = DaemonState(isCacheReady = true)
        val packageManager = object {
            fun asBinder() = object {
                fun isBinderAlive() = true
            }
        }
        ConfigCache.packageManager = packageManager

        // Act
        ConfigCache.ensureCacheReady()

        // Assert
        Assert.assertTrue(ConfigCache.state.isCacheReady)
    }

    @Test
    fun `test updateManager when uninstalled is true`() {
        // Arrange
        ConfigCache.state = DaemonState(managerUid = 123)

        // Act
        ConfigCache.updateManager(true)

        // Assert
        Assert.assertEquals(-1, ConfigCache.state.managerUid)
    }

    @Test
    fun `test updateManager when uninstalled is false and package info is found`() {
        // Arrange
        ConfigCache.state = DaemonState(managerUid = -1)
        val packageManager = object {
            fun getPackageInfoCompat(packageName: String, flags: Int, userId: Int) =
                object {
                    val applicationInfo = object {
                        val uid = 123
                    }
                }
        }
        ConfigCache.packageManager = packageManager

        // Act
        ConfigCache.updateManager(false)

        // Assert
        Assert.assertEquals(123, ConfigCache.state.managerUid)
    }

    @Test
    fun `test isManager when uid matches manager uid`() {
        // Arrange
        ConfigCache.state = DaemonState(managerUid = 123)

        // Act
        val result = ConfigCache.isManager(123)

        // Assert
        Assert.assertTrue(result)
    }

    @Test
    fun `test isManager when uid does not match manager uid`() {
        // Arrange
        ConfigCache.state = DaemonState(managerUid = 123)

        // Act
        val result = ConfigCache.isManager(456)

        // Assert
        Assert.assertFalse(result)
    }
}
```