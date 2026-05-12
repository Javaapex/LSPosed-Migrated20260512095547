**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Expected Result |
| --- | --- | --- |
| `AccessibilityUtils.isAnimationEnabled(ContentResolver cr)` | Returns true if animation is enabled | `true` when animation is enabled, `false` otherwise |
| `ActivityManager` | Returns various constants | Constants are correctly defined |
| `ActivityManagerService.Lifecycle.getService()` | Returns the service instance | Throws `UnsupportedOperationException` |
| `ActivityManagerService.Lifecycle.findProcessLocked(String process, int userId, String callName)` | Finds a process | Throws `UnsupportedOperationException` |

### Automated Test Plan

#### Integration/API Checks

* Verify `AccessibilityUtils.isAnimationEnabled(ContentResolver cr)` returns correct result
* Verify `ActivityManager` constants are correctly defined
* Verify `ActivityManagerService.Lifecycle.getService()` throws `UnsupportedOperationException`
* Verify `ActivityManagerService.Lifecycle.findProcessLocked(String process, int userId, String callName)` throws `UnsupportedOperationException`

#### Regression Suite

* Run existing unit tests to ensure no regressions
* Run existing integration tests to ensure no regressions

### Manual Test Cases

#### Top User Flows

1. **Animation Enablement**
	* Steps:
		1. Set animation scale to 0.0f
		2. Verify `AccessibilityUtils.isAnimationEnabled(ContentResolver cr)` returns `false`
	* Expected Result: `AccessibilityUtils.isAnimationEnabled(ContentResolver cr)` returns `false`
2. **Activity Manager Constants**
	* Steps:
		1. Verify `ActivityManager` constants are correctly defined
	* Expected Result: Constants are correctly defined
3. **Activity Manager Service**
	* Steps:
		1. Verify `ActivityManagerService.Lifecycle.getService()` throws `UnsupportedOperationException`
		2. Verify `ActivityManagerService.Lifecycle.findProcessLocked(String process, int userId, String callName)` throws `UnsupportedOperationException`
	* Expected Result: Both methods throw `UnsupportedOperationException`

### Version-Migration Focus

* Tests likely to break due to dependency/runtime version changes:
	+ `AccessibilityUtils.isAnimationEnabled(ContentResolver cr)` may break if `Settings.Global` API changes
	+ `ActivityManager` constants may break if Android API changes
	+ `ActivityManagerService.Lifecycle.getService()` and `findProcessLocked(String process, int userId, String callName)` may break if Android API changes