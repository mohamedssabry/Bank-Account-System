package com.example.Bank.Account;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BankAccount {

    private double balance;
    private boolean frozen;
    private Map<String, List<String>> history = new HashMap<>();

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
        this.frozen = false;

        history.put("DEPOSIT", new ArrayList<>());
        history.put("WITHDRAWAL", new ArrayList<>());
    }

    public double getBalance() {
        return balance;
    }

    public boolean isFrozen() {
        return frozen;
    }

    public void setFrozen(boolean frozen) {
        this.frozen = frozen;
    }

    public String deposit(double amount) {
        if (frozen) {
            return "الحساب مجمد، لا يمكن إجراء الإيداع";
        }

        if (amount <= 0) {
            return "المبلغ غير صحيح";
        }

        balance += amount;
        history.get("DEPOSIT").add("+" + amount + " | Balance: " + balance);
        return "تم الإيداع بنجاح";
    }

    public String withdrawal(double amount) {
        if (frozen) {
            return "الحساب مجمد، لا يمكن إجراء السحب";
        }

        if (amount <= 0) {
            return "المبلغ غير صحيح";
        }

        if (amount > 500) {
            return "الحد الأقصى للسحب في العملية الواحدة هو 500";
        }

        if (amount <= balance) {
            balance -= amount;
            history.get("WITHDRAWAL").add("-" + amount + " | Balance: " + balance);
            return "تم السحب بنجاح";
        }

        return "رصيد غير كافي";
    }

    public void searchByType(String type) {
        type = type.toUpperCase();

        if (history.containsKey(type)) {
            List<String> list = history.get(type);

            if (list.isEmpty()) {
                System.out.println("لا يوجد معاملات من هذا النوع");
            } else {
                System.out.println("\n--- " + type + " ---");
                for (String record : list) {
                    System.out.println(record);
                }
            }
        } else {
            System.out.println("نوع غير صحيح (DEPOSIT / WITHDRAWAL)");
        }
    }

    public void showHistory() {
        System.out.println("\n--- DEPOSIT ---");
        if (history.get("DEPOSIT").isEmpty()) {
            System.out.println("لا يوجد إيداعات");
        } else {
            for (String r : history.get("DEPOSIT")) {
                System.out.println(r);
            }
        }

        System.out.println("\n--- WITHDRAWAL ---");
        if (history.get("WITHDRAWAL").isEmpty()) {
            System.out.println("لا يوجد سحوبات");
        } else {
            for (String r : history.get("WITHDRAWAL")) {
                System.out.println(r);
            }
        }
    }

    public String getHistoryAsString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- DEPOSIT ---\n");
        if (history.get("DEPOSIT").isEmpty()) {
            sb.append("لا يوجد إيداعات\n");
        } else {
            for (String r : history.get("DEPOSIT")) {
                sb.append(r).append("\n");
            }
        }

        sb.append("\n--- WITHDRAWAL ---\n");
        if (history.get("WITHDRAWAL").isEmpty()) {
            sb.append("لا يوجد سحوبات\n");
        } else {
            for (String r : history.get("WITHDRAWAL")) {
                sb.append(r).append("\n");
            }
        }
        return sb.toString();
    }
}

//     public String searchByTypeAsString(String type) {
//         type = type.toUpperCase();
//         StringBuilder sb = new StringBuilder();

//         if (history.containsKey(type)) {
//             List<String> list = history.get(type);
//             if (list.isEmpty()) {
//                 sb.append("لا يوجد معاملات من هذا النوع\n");
//             } else {
//                 sb.append("\n--- ").append(type).append(" ---\n");
//                 for (String record : list) {
//                     sb.append(record).append("\n");
//                 }
//             }
//         } else {
//             sb.append("نوع غير صحيح (DEPOSIT / WITHDRAWAL)\n");
//         }
//         return sb.toString();
//     }
// }
