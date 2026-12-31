# Architecture

Sample data -> Main -> one module per milestone -> output

1. BotDetector  : count array
2. CouponSolver : dynamic programming
3. RangeSales   : prefix sums
4. BundleFinder : sorting and two pointers
5. PackingRate  : binary search on the answer
6. LruCache     : HashMap and doubly linked list

The modules are independent. Main calls each one.
