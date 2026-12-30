package program_3;


import java.math.BigDecimal;
import java.util.Objects;

public final class BankAccount {
   private final String accountNumber;
   private String ownerName;
   private BigDecimal balance;

   public BankAccount(String var1, String var2, BigDecimal var3) {
      this.accountNumber = requireText(var1, "Account number");
      this.ownerName = requireText(var2, "Owner name");
      this.balance = requireNonNegative(var3);
   }

   public String getAccountNumber() {
      return this.accountNumber;
   }

   public String getOwnerName() {
      return this.ownerName;
   }

   public synchronized BigDecimal getBalance() {
      return this.balance;
   }

   public void setOwnerName(String var1) {
      this.ownerName = requireText(var1, "Owner name");
   }

   public synchronized void setBalance(BigDecimal var1) {
      this.balance = requireNonNegative(var1);
   }

   public synchronized void deposit(BigDecimal var1) {
      this.balance = this.balance.add(requirePositive(var1));
   }

   public synchronized void withdraw(BigDecimal var1) {
      BigDecimal var2 = requirePositive(var1);
      if (var2.compareTo(this.balance) > 0) {
         throw new IllegalStateException("Insufficient funds");
      } else {
         this.balance = this.balance.subtract(var2);
      }
   }

   private static String requireText(String var0, String var1) {
      if (var0 != null && !var0.trim().isEmpty()) {
         return var0;
      } else {
         throw new IllegalArgumentException(var1 + " is required");
      }
   }

   private static BigDecimal requireNonNegative(BigDecimal var0) {
      Objects.requireNonNull(var0, "Amount is required");
      BigDecimal var1 = new BigDecimal(var0.toString());
      if (var1.signum() < 0) {
         throw new IllegalArgumentException("Amount cannot be negative");
      } else if (var1.stripTrailingZeros().scale() > 2) {
         throw new IllegalArgumentException("At most 2 decimal places");
      } else {
         return var1;
      }
   }

   private static BigDecimal requirePositive(BigDecimal var0) {
      BigDecimal var1 = requireNonNegative(var0);
      if (var1.signum() == 0) {
         throw new IllegalArgumentException("Amount must be greater than zero");
      } else {
         return var1;
      }
   }
}
