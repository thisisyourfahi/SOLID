# L: Liskov Substitution Principle (LSP)

> **Anywhere you use a parent class, you should be able to use any of its child classes instead, and nothing should break.** A child may do *more* than the parent, but never *less* than the parent promised.

## Explanation

In Java, a child class inherits from a parent class, and a variable of the parent type can hold a child object. Code that uses the parent type doesn't know or care which child it really got. It just trusts the parent's promises.

LSP says every child must keep **all** the promises the parent made. If a child can't keep a promise, it breaks every piece of code that trusted the parent, and that code usually can't even tell until it crashes.

Warning signs that a child violates LSP:

- A child method that throws an "unsupported" exception.
- A child method that is empty or silently does nothing.
- Code using the parent that has to check "is this the special child?" to survive.

When you see these, the problem is usually that the parent promised too much. The fix is to split the promises: keep in the parent only what **all** children can do, and move the extra abilities into a more specific class.

## Real-life example

A university garage has cars, buses and a rickshaw. Every morning the garage supervisor walks down the line and presses the **start engine** button on every vehicle. Cars and buses start. The rickshaw has no engine, so the supervisor's routine breaks halfway.

The supervisor did nothing wrong. He trusted the label "vehicle". The rickshaw is the one that didn't live up to it.

## Example in this demo: the garage

**Files in the demo**

- before: Vehicle, Car, Bus, Rickshaw, Garage, Main
- after: Vehicle, MotorVehicle, Car, Bus, Rickshaw, Garage, Main

**Before (breaks LSP).** **Vehicle** promises two things: it can start its engine and it can move. **Car**, **Bus** and **Rickshaw** all inherit from it. But **Rickshaw** has no engine, so its start-engine method just throws an error: "Rickshaw has no engine!"

The **Garage** goes through an array of vehicles, starting the engine of each one and then moving it. The program prints the car and bus starting and moving, then **crashes at the rickshaw**.

The Garage is written correctly. It used the parent type and trusted its promise. **Rickshaw broke the promise**, so the child is at fault.

**The wrong fix** is teaching the Garage to skip rickshaws. Then the Garage has to know about every special child, and each new one means editing it again. That also breaks OCP.

**After (follows LSP).** The parent promised too much, because not every vehicle has an engine. So the promises are split:

- **Vehicle** keeps only what **all** vehicles can do: move.
- **MotorVehicle** is a new class under Vehicle that adds starting an engine.
- **Car** and **Bus** inherit from MotorVehicle.
- **Rickshaw** inherits from Vehicle only (no engine, so no engine promise).
- **Garage** has two routines: the morning engine check accepts only motor vehicles, and "move everything" accepts any vehicle.

Now the engine check starts and moves the car and bus, and "move everything" moves the car, bus and rickshaw. Nothing crashes. And if someone tries to put a rickshaw into the engine check, **the compiler refuses** with an error saying a Rickshaw cannot be converted to MotorVehicle. The mistake is caught before the program even runs.

| | Before | After |
| --- | --- | --- |
| Vehicle promises | Start engine and move | Only move |
| Rickshaw | Breaks the promise (throws an error) | Never made that promise |
| Garage morning check | Crashes while running | Rickshaw can't even enter it |
| Where the error shows up | Running program | Compiler |

## Common confusions

- **"A rickshaw IS a vehicle in real life."** True, but LSP is about the **promises in your code**, not real-life words. The parent decides the promises. If a child can't keep them, the inheritance tree is wrong.
- **"I'll just catch the error."** That hides the problem and forces every user of the parent to know about special children.
- A child may do **more** than the parent (like a car adding a sunroof). It must never do **less**.
- A **silent no-op is also a violation.** If a sailboat overrides start-engine with a message "No engine, skipping" and does nothing, nothing crashes, but the caller believes an engine started when it didn't. That is worse than a crash. The fix is to make the sailboat a plain Vehicle, not a MotorVehicle.
