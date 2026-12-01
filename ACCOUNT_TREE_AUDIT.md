# Account Tree Audit

Date: 2026-08-02

## Application Summary

The project is a Java/JavaFX desktop PlayStation shop application using MySQL. Financial data is stored directly in the existing schema dump `playstation.sql`.

The active application code uses the organized source layout under `src/playstation/controller`, `src/playstation/db`, `src/playstation/fxml`, and `src/playstation/reports`.

## Existing Account Tables

Parent account table: `father`

Columns found and improved:
- `ID`
- `Name`
- `account_code`
- `account_category`
- `account_status`
- `system_account_key`
- `display_order`
- `description`

Child account table: `son`

Columns found and improved:
- `Id`
- `father_id`
- `name`
- `account_code`
- `account_category`
- `account_status`
- `system_account_key`
- `display_order`
- `description`
- `is_transaction_account`

The tree is a two-level tree: `father.ID` to `son.father_id`.

## Customer And Player Tables

Customer financial accounts currently live in existing `son` rows with `account_category = 'CUSTOMER'`.

Player table: `players`

Important columns:
- `id`
- `playerName`
- `telPhone`
- `points`
- `type`
- `customer_account_id`
- `is_guest`

`players.customer_account_id` links a player to the responsible customer account when needed.

## Payment And Balance Sources

There was no clean payment-method source before the change. The app inferred cash or debt from:
- `receiptinformation.paied`
- `lifeofcustomer.addMoney`
- `lifeofcustomer.minsMoney`
- `enteroutmoney.total`
- hard-coded transaction numbers such as `11`

The improved schema supports:
- `payment_method`: `CASH` or `CREDIT`
- `payment_status`: `PAID`, `UNPAID`, or `PARTIALLY_PAID`
- `paid_amount`
- `remaining_amount`

Customer debt balance source:

```sql
SUM(lifeofcustomer.addMoney) - SUM(lifeofcustomer.minsMoney)
```

Cash balance source:

```sql
SUM(enteroutmoney.total)
```

## Financial Operations Found

- PlayStation session start and close: `followingController`, `followingdevice`, `receiptinformation`, `lifeofcustomer`, `enteroutmoney`
- Direct product sale: `liveReceiptController`, `receiptinformation`, `lifeofcustomer`, `enteroutmoney`
- Table product sale: `TableOrderController`, `tables`, `customerreceiptmaininfo`, `customerreceiptdetailedinfo`, `lifeofcustomer`
- Inventory purchase: `CafeBuyGoodsController`, `CafeBuyGoodsEditController`, `cafebuymaininfo`, `cafebuydetails`, `lifeofcustomer`
- Customer debt payment: `receivingMoneyFromController`, `lifeofcustomer`, `enteroutmoney`
- Expenses/outgoing money: `outMoneyToController`, `enteroutmoney`
- Safe/cash reports: `showMoneyInSafeController`, `enteroutmoney`
- Customer balance/report screens: `oldMoneyController`, `accounSummaryController`

## Problems Found

- `father` and `son` had no stable account codes or system keys.
- Account category was inferred from hard-coded IDs or names.
- Customers, suppliers, revenues, and cash could be mixed under the same simple two-level tree.
- Device closing stored paid cash activity against the player/customer account even when the sale was fully paid in cash.
- `enteroutmoney.account_id = 31` existed without a matching `son.Id = 31` in the exported SQL.
- The application used hard-coded IDs and name lookups for important accounts.
- Players and customer accounts were treated as the same thing in several screens.

## Required Columns Added

- `account_code`: stable unique sorting/display code, independent of database ID.
- `account_category`: separates `CASH`, `CUSTOMER`, `CUSTOMER_DEBT`, `REVENUE`, `EXPENSE`, `SUPPLIER`, `EQUITY`.
- `account_status`: supports active and archived accounts.
- `system_account_key`: stable lookup key for system accounts instead of hard-coded IDs.
- `display_order`: stable account-tree ordering.
- `description`: account purpose.
- `is_transaction_account`: prevents using parent/group accounts where child transaction accounts are required.
- `players.customer_account_id`: links player identity to responsible customer account.
- `players.is_guest`: identifies guest players.
- payment columns in existing transaction tables: classify cash/credit and paid/remaining amounts without adding tables.

## Improved Account Organization

Parent accounts:
- `1000` Cash, key `MAIN_CASH`
- `1200` Customer debts, key `CUSTOMER_DEBT`
- `3000` Owner equity, key `OWNER_EQUITY`
- `4000` Revenue, key `MAIN_REVENUE`
- `5000` Expenses, key `MAIN_EXPENSE`
- `2100` Suppliers, key `SUPPLIERS`

Important child/system accounts:
- `1100` Cash on hand, key `CASH_ON_HAND`
- `4100` PlayStation session revenue, key `SESSION_REVENUE`
- `4111` to `4116` device revenue accounts, keys `DEVICE_1` to `DEVICE_6`
- `4200` Cafe/product sales, key `PRODUCT_SALES`
- `4210` Direct product sales, key `DIRECT_PRODUCT_SALES`
- `4300` Cyber revenue, key `CYBER_REVENUE`
- customer rows categorized as `CUSTOMER`
- supplier/inventory rows categorized as `SUPPLIER`

## Files Modified

- `playstation.sql`
- `src/playstation/playstation.sql`
- `src/playstation/db/Database.java`
- `src/playstation/controller/sonController.java`
- `src/playstation/controller/followingController.java`
- `src/playstation/controller/contollerOfcontrol.java`
- `src/playstation/controller/playerController.java`
- `src/playstation/controller/TablesController.java`
- `src/playstation/controller/liveReceiptController.java`
- `src/playstation/controller/liveReceiptEditController.java`
- `src/playstation/controller/TableOrderController.java`
- `src/playstation/controller/CafeBuyGoodsController.java`
- `src/playstation/controller/CafeBuyGoodsEditController.java`
- `src/playstation/controller/oldMoneyController.java`

## Validation Performed

- Clean import into `playstation_codex_test`: passed.
- Table count after import: 25.
- Orphan `enteroutmoney.account_id` rows after import: 0.
- Duplicate child account codes after import: 0.
- Java compile with `javac`: passed.
- JavaFX startup against test database: application stayed running until command timeout, indicating startup reached the UI process.
- Device opening no longer shows the customer/player selection screen; it opens the device-following screen directly.
- Existing device-like customer rows `4-1`, `4-2`, `5-1`, `5-2`, `5-3` are now device revenue accounts.
- `newdevice.device_account_id` is the source link from a device to its account-tree transaction account.

## Remaining Risks

- Some legacy screens still use account-name lookups because the application has no repository/service layer.
- Existing historical transactions do not all have explicit `payment_method` values; old data was not blindly classified.
- Refund/cancellation behavior still needs manual workflow testing before claiming complete production coverage.
- The repository contains many pre-existing moved/deleted/untracked files unrelated to this work.
