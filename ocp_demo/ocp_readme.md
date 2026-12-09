# O: Open/Closed Principle (OCP)

> **Open for extension, closed for modification.**
> Add new features by adding new code, not by editing code that already works.

## Folder structure

```
solid/
└── ocp_demo/
    ├── README.md
    ├── before/                  (if-else version, breaks OCP)
    │   ├── FeeCalculator.java
    │   └── Main.java
    └── after/                   (interface version, follows OCP)
        ├── FeePolicy.java
        ├── RegularFee.java
        ├── MeritScholarshipFee.java
        ├── SiblingDiscountFee.java
        ├── FeeCalculator.java
        └── Main.java
```

**Run either version:**

```bash
cd before        # or: cd after
javac *.java
java Main
```

## 1. Picture it first

Your laptop has a USB port. You plug in a new device (mouse, pendrive, fan) and it just works. Nobody opens the laptop and rewires the motherboard for each new device.

- **Open for extension:** you can keep adding new devices.
- **Closed for modification:** the laptop itself stays untouched.

## 2. One new Java tool: `interface`

OCP needs an **interface**. It's a contract: a list of method names a class promises to have. Like the USB port shape: any device with that plug fits.

```java
public interface FeePolicy {
    double calculate(double baseFee);   // no body, just the promise
}
```

A class that signs the contract uses `implements` and must write the method body.

## 3. The bad version (`before/`)

A university calculates tuition: regular pays full, merit scholarship gets 50% off, sibling discount gets 20% off.

```java
// before/FeeCalculator.java
public class FeeCalculator {

    public double calculateFee(String type, double baseFee) {
        if (type.equals("regular")) {
            return baseFee;
        } else if (type.equals("merit")) {
            return baseFee * 0.5;      // 50% off
        } else if (type.equals("sibling")) {
            return baseFee * 0.8;      // 20% off
        } else {
            return baseFee;
        }
    }
}
```

```java
// before/Main.java
public class Main {
    public static void main(String[] args) {
        FeeCalculator calculator = new FeeCalculator();
        double baseFee = 50000;

        System.out.println("Regular: " + calculator.calculateFee("regular", baseFee));
        System.out.println("Merit  : " + calculator.calculateFee("merit", baseFee));
        System.out.println("Sibling: " + calculator.calculateFee("sibling", baseFee));
    }
}
```

Output:

```
Regular: 50000.0
Merit  : 25000.0
Sibling: 40000.0
```

## 4. What's wrong with it?

The university announces a new **need-based discount (30% off)**. You must open `calculateFee()` and add another `else if`.

Why that hurts:

- You edit code that was already working and tested. One typo and merit or sibling fees break.
- Every new type makes the chain longer. After 10 types it's a mess.
- Everyone's changes land in this one method, so teammates clash.

**Smell to remember:** a growing if-else/switch chain where each new type means editing it again.

## 5. The fix (`after/`)

Each fee rule becomes its own class that signs the `FeePolicy` contract.

```java
// after/FeePolicy.java
public interface FeePolicy {
    double calculate(double baseFee);
}
```

```java
// after/RegularFee.java
public class RegularFee implements FeePolicy {

    @Override
    public double calculate(double baseFee) {
        return baseFee;
    }
}
```

```java
// after/MeritScholarshipFee.java
public class MeritScholarshipFee implements FeePolicy {

    @Override
    public double calculate(double baseFee) {
        return baseFee * 0.5;      // 50% off
    }
}
```

```java
// after/SiblingDiscountFee.java
public class SiblingDiscountFee implements FeePolicy {

    @Override
    public double calculate(double baseFee) {
        return baseFee * 0.8;      // 20% off
    }
}
```

The calculator no longer knows any specific rule. It just asks whichever policy it's given:

```java
// after/FeeCalculator.java
public class FeeCalculator {

    public double calculateFee(FeePolicy policy, double baseFee) {
        return policy.calculate(baseFee);
    }
}
```

```java
// after/Main.java
public class Main {
    public static void main(String[] args) {
        FeeCalculator calculator = new FeeCalculator();
        double baseFee = 50000;

        System.out.println("Regular: " + calculator.calculateFee(new RegularFee(), baseFee));
        System.out.println("Merit  : " + calculator.calculateFee(new MeritScholarshipFee(), baseFee));
        System.out.println("Sibling: " + calculator.calculateFee(new SiblingDiscountFee(), baseFee));
    }
}
```

The output is identical to `before/`. Behavior didn't change, only the structure did.

## 6. The payoff: adding the need-based discount

**Create one new file.** Nothing existing is edited:

```java
// after/NeedBasedFee.java  (NEW file)
public class NeedBasedFee implements FeePolicy {

    @Override
    public double calculate(double baseFee) {
        return baseFee * 0.7;      // 30% off
    }
}
```

Then use it in `Main` with one extra line:

```java
System.out.println("Need-based: " + calculator.calculateFee(new NeedBasedFee(), baseFee));
```

Output now ends with:

```
Need-based: 35000.0
```

| File | Touched? |
| --- | --- |
| `FeeCalculator.java` | No |
| `RegularFee`, `MeritScholarshipFee`, `SiblingDiscountFee` | No |
| `FeePolicy.java` | No |
| `NeedBasedFee.java` | New file |
| `Main.java` | One new line (it's where you pick which policy to use) |

The working logic stayed **closed**, and the system stayed **open** for the new type.

## 7. Before vs after at a glance

| | `before/` | `after/` |
| --- | --- | --- |
| New discount type | Edit the `if-else` in `FeeCalculator` | Add a new class |
| Risk to old types | Yes, same method | No, separate classes |
| Typo in type name (`"Merit"`) | Silently charges full fee | Compile error (no strings to mistype) |
| Adding 10 more types | Giant chain | 10 small files |

## 8. Common confusions

- OCP doesn't mean you never edit any file. Somewhere (here, `Main`) you still choose which policy to use. What you avoid is editing the logic that already works.
- Don't make interfaces for everything. Use OCP when you see a growing if-else on "type" that will keep getting new cases.

## 9. Self-check

Spot an OCP violation when you see:

- an `if-else` / `switch` on a type or string that grows with every new case
- "to add X, I have to edit the same method again"

## 10. Practice

1. In `before/`, someone types `"Merit"` (capital M) instead of `"merit"`. What fee comes out, and why is that dangerous?
2. A new "Sports quota" waiver (60% off) arrives. In `after/`, which files do you create or edit?

<details>
<summary>Answers</summary>

1. It matches nothing, so it falls to the last `else` and returns the **full fee (50000.0)**. The student is overcharged and there is no error to warn you.
2. Create `SportsQuotaFee.java` (implements `FeePolicy`, returns `baseFee * 0.4`) and add one line in `Main`. `FeeCalculator`, `FeePolicy` and the other policies stay untouched.

</details>