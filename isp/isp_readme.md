# I: Interface Segregation Principle (ISP)

> **Don't force a class to depend on methods it doesn't use.** Many small, specific interfaces are better than one big one.

## Explanation

An interface is a contract: a list of methods that a class promises to have. If you make one big contract with every possible method, then every class that signs it must provide **all** of them, even the ones that make no sense for it.

When that happens, the class usually fills the unwanted methods with an error or an empty body. That causes problems:

- The class pretends it can do something it can't, so callers get surprised, often with a crash while running.
- Any change to one method in the big contract disturbs every class that signed it, even the ones that never use that method.
- It's the same promise-breaking problem as in LSP, caused here by a contract that is too big.

ISP says: split the big contract into small ones, one per ability. A class then signs only the contracts it can really keep, and a class that can do several things simply signs several (in Java, a class can implement more than one interface).

## Real-life example

You want only mobile data, but the telecom company sells one fixed bundle: data plus minutes plus SMS. You must take the whole bundle and pay for the parts you never use.

A better company sells small separate packs: a data pack, a minutes pack and an SMS pack. You pick only what you need, and someone who wants all three picks all three.

## Example in this demo: campus office machines

**Files in the demo**

- before: OfficeMachine, AllInOnePrinter, BasicPrinter, Main
- after: DocumentPrinter, DocumentScanner, DocumentCopier, AllInOnePrinter, BasicPrinter, Main

**Before (breaks ISP).** One big contract, **OfficeMachine**, promises three abilities: print, scan and photocopy.

- **AllInOnePrinter** can do all three, so it is fine.
- **BasicPrinter** can only print. But it signed the big contract, so it is forced to write scan and photocopy too. Since it can't really do them, it throws an error: "Basic printer cannot scan!"

The program loops over both machines and asks each to print. Both print fine. Then it loops over both and asks each to scan. The all-in-one scans, and the program **crashes at the basic printer**.

The problems are:

- The basic printer is forced to depend on methods it doesn't use and can't do.
- Code that only wants to print still sees scan and photocopy on the contract, and can call them by mistake.
- If the scan method ever changes, the basic printer has to be touched too, for no reason.

**After (follows ISP).** The big contract is split into three small ones, one per ability:

- **DocumentPrinter** promises print.
- **DocumentScanner** promises scan.
- **DocumentCopier** promises photocopy.

Each machine signs only what it can really do:

- **AllInOnePrinter** signs all three.
- **BasicPrinter** signs only DocumentPrinter. It has no fake or empty methods.

Now the printing loop works with both machines, and the scanning loop only contains machines that can scan. Nothing crashes. And if someone tries to put the basic printer in the scanner list, **the compiler refuses** with an error saying BasicPrinter cannot be converted to DocumentScanner. The mistake is caught before the program even runs.

| | Before | After |
| --- | --- | --- |
| Contracts | One big contract with 3 abilities | 3 small contracts, 1 ability each |
| Basic printer | Forced to write scan and photocopy that throw errors | Only has print |
| Scanning with the basic printer | Crashes while running | Not possible, compiler stops it |
| Changing the scan method | Disturbs the basic printer too | Only affects scanners |

## How to spot a violation

- A class that implements an interface method with an empty body or an "unsupported" error.
- An interface with many unrelated methods ("and" in its description: "prints and scans and photocopies").
- Classes that have to change just because a method they never use changed.

## Common confusions

- ISP doesn't mean one method per interface. Methods that always belong together (like open and close for a file) can stay in one interface. Split by **ability**, not by method count.
- ISP and SRP sound similar. SRP is about classes having one job. ISP is about **contracts (interfaces)** not forcing users to depend on things they don't need.
- A forced empty or throwing method also breaks LSP, so ISP violations often show up as LSP violations too.