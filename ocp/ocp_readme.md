# O: Open/Closed Principle (OCP)

> **Open for extension, closed for modification.** Add new features by adding new code, not by editing code that already works.

## Explanation

When a new requirement arrives, you should be able to satisfy it by **adding** something new, not by **opening and changing** code that is already tested and working.

The usual warning sign is a growing chain of if-else (or switch) checks on a "type", where every new type means editing the same method again. Every edit risks breaking the old cases, and the method keeps growing.

The fix is to give each case its own small class, all following the same contract (in Java, an **interface**: a list of methods a class promises to have). The main code then talks only to the contract and never needs to know the specific cases. A new case becomes a new class.

## Real-life example

Your laptop has a USB port. You plug in a new device (mouse, pendrive, fan) and it just works. Nobody opens the laptop and rewires the motherboard for each new device.

- **Open for extension:** you can keep adding new devices.
- **Closed for modification:** the laptop itself stays untouched.

## Example in this demo: tuition fee calculator

**Files in the demo**

- before: FeeCalculator, Main
- after: FeePolicy, RegularFee, MeritScholarshipFee, SiblingDiscountFee, FeeCalculator, Main

A university calculates tuition from a base fee of 50000: regular students pay full, merit scholarship gets 50% off, and sibling discount gets 20% off.

**Before (breaks OCP).** One calculator method checks the student type as a text and uses an if-else chain: if "regular" it returns the full fee, else if "merit" it takes 50% off, else if "sibling" it takes 20% off, otherwise it returns the full fee. The results are 50000, 25000 and 40000.

It works, but then the university announces a **need-based discount (30% off)**. You must open that method and add another branch. This hurts because:

- You edit code that already worked. One typo and merit or sibling fees break.
- Every new type makes the chain longer.
- Everyone's changes land in the same method, so teammates clash.
- A typo in the type text, like "Merit" with a capital M, matches nothing and silently falls to the last branch. The student is charged the **full fee** with no error to warn you.

**After (follows OCP).** Each fee rule becomes its own class that follows the same contract:

- **FeePolicy** is the contract: "give me a base fee and I'll return the final fee."
- **RegularFee**, **MeritScholarshipFee** and **SiblingDiscountFee** each follow the contract in their own way.
- **FeeCalculator** no longer knows any specific rule. It just asks whichever policy it is given.
- **Main** chooses which policy to use.

The results are the same as before: 50000, 25000 and 40000.

**Adding the need-based discount now.** Create one new class, **NeedBasedFee**, that follows the contract and takes 30% off, then add one line in Main to use it. The result is 35000.

| What | Touched? |
| --- | --- |
| FeeCalculator | No |
| FeePolicy | No |
| Regular, Merit, Sibling policies | No |
| NeedBasedFee | New class |
| Main | One new line (it's where you choose the policy) |

The working logic stayed **closed**, and the system stayed **open** for the new type.

**Before vs after**

| | Before | After |
| --- | --- | --- |
| New discount type | Edit the if-else chain | Add a new class |
| Risk to old types | Yes, same method | No, separate classes |
| Typo in type name | Silently charges full fee | Not possible, no text to mistype |
| 10 more types | A giant chain | 10 small classes |

## How to spot a violation

- An if-else or switch on a type or text that grows with every new case.
- "To add X, I have to edit the same method again."

## Common confusions

- OCP doesn't mean you never edit any file. Somewhere (here, Main) you still choose which policy to use. What you avoid is editing the logic that already works.
- Don't make interfaces for everything. Use OCP when you see a growing if-else on "type" that will keep getting new cases.
