# Basic Java

Small exercises on Java basics that come up in the concurrency problems.

## Exercises

- [B01_StaticVsInstanceFields](B01_StaticVsInstanceFields.java) - Static vs instance fields
- [B02_StaticMethodLimits](B02_StaticMethodLimits.java) - What a static method cannot do
- [B03_InnerVsStaticNested](B03_InnerVsStaticNested.java) - Inner class vs static nested class
- [B04_ThisKeyword](B04_ThisKeyword.java) - this
- [B05_PrivateConstructor](B05_PrivateConstructor.java) - Private constructor
- [B06_AutoboxingAndIntegerCache](B06_AutoboxingAndIntegerCache.java) - Autoboxing and the Integer cache
- [B07_PassByValueReferences](B07_PassByValueReferences.java) - References and pass by value
- [B08_EffectivelyFinal](B08_EffectivelyFinal.java) - Effectively final and captured variables
- [B09_LambdaVsAnonymousThis](B09_LambdaVsAnonymousThis.java) - this in lambda vs anonymous class
- [B10_FinalKeyword](B10_FinalKeyword.java) - final: variable vs object
- [B11_ObjectIdentity](B11_ObjectIdentity.java) - Object identity: ==, equals, hashCode
- [B12_ClassObjects](B12_ClassObjects.java) - Class objects: Foo.class and getClass()
- [B13_BadLockChoices](B13_BadLockChoices.java) - Bad lock candidates (no threads, just identity)
- [B14_TryFinally](B14_TryFinally.java) - try / finally
- [B15_ObjectCreationPerCall](B15_ObjectCreationPerCall.java) - Created once vs created per call

## Findings per exercise

### B01: Static vs instance fields

- 

### B02: What a static method cannot do

- A static method belongs to the class, so it can directly use only what belongs to the class (static fields and methods), not instance fields. Instance members belong to individual objects, and a static method has no current object (no `this`), so a bare instance field name doesn't say which object's field I mean. It can still use instance members if I give it an object (`obj.count`).

### B03: Inner class vs static nested class

- 

### B04: this

- 

### B05: Private constructor

- 

### B06: Autoboxing and the Integer cache

- 

### B07: References and pass by value

- 

### B08: Effectively final and captured variables

- 

### B09: this in lambda vs anonymous class

- 

### B10: final: variable vs object

- 

### B11: Object identity: ==, equals, hashCode

- 

### B12: Class objects: Foo.class and getClass()

- 

### B13: Bad lock candidates (no threads, just identity)

- 

### B14: try / finally

- 

### B15: Created once vs created per call

- 

