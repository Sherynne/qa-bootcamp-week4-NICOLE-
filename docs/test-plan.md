# Toolshop Release 2.4 – Test Plan

**Feature:** Product search, category filtering, price filtering and sorting  
**Application:** Toolshop  
**Test environment:** Live Toolshop website and API  
**Planned duration:** Three days  
**Plan status:** Draft – assumptions pending product-owner confirmation  
**Release representation:** The live site is being used as a stand-in for release 2.4. Any recommendation is conditional on the live site matching the release candidate.

## 1. Scope

The purpose of this test effort is to assess whether shoppers can find products accurately and efficiently using search, category filters, price filters and sorting.

The following features and behaviours are in scope:

| ID | Area | What will be tested | Priority |
|---|---|---|---|
| S1 | Product search | Exact and partial product-name searches, case handling, no-match searches and empty searches. | High |
| S2 | Category filtering | Filtering by category, parent category and subcategory; verify the products returned. | High |
| S3 | Price filtering | Minimum and maximum prices, inclusive boundaries, one-sided ranges if supported, invalid ranges and exclusion of out-of-range products. | High |
| S4 | Sort by name | Alphabetical ordering in each supported direction. | High |
| S5 | Sort by price | Numeric price ordering in each supported direction, including equal-price products. | High |
| S6 | Combined discovery | Search, category filtering, price filtering and sorting used together; changing one control should not unexpectedly clear the others. | High |
| S7 | API behaviour | Validate product search, category and price filters, sorting, pagination and response data. Compare API results with UI results. | High |
| S8 | Pagination | Confirm that sorting applies to the complete matching result set and that paging does not introduce missing or duplicated products. | High |
| S9 | Performance | Measure response times for representative search, filtering and sorting requests under normal test conditions. | Medium |
| S10 | Usability | Check result counts, empty-state messages, active filter visibility and clearing/resetting filters. | Medium |
| S11 | Dynamic catalogue | Discover products and category identifiers at runtime; do not hard-code catalogue counts, product IDs or category IDs. | High |

Testing will combine exploratory/manual checks, TypeScript UI automation and TypeScript API automation. Findings will be recorded with reproducible steps and evidence such as screenshots, request URLs, response bodies and test output.

## 2. Exclusions

The following areas are excluded from this focused release test because they are outside the product-discovery requirements or cannot be tested thoroughly within the three-day timebox.

| ID | Excluded area | Reason |
|---|---|---|
| E1 | User registration and login workflows | Authentication is not part of the search, filter and sort requirements. |
| E2 | Shopping cart and checkout workflows | Purchasing workflows are outside the defined feature scope. |
| E3 | Payment processing | Payment functionality is unrelated to this release feature. |
| E4 | Order management and delivery tracking | These workflows are outside product discovery. |
| E5 | Full security penetration testing | The timebox is focused on functional product discovery. Relevant input-handling or access issues noticed during testing will still be recorded, but this is not a security assessment. |
| E6 | Exhaustive testing across every browser and device | The timebox does not allow a full compatibility matrix. Testing will use the agreed primary browser/environment. |
| E7 | Full-scale load, stress and soak testing | This requires additional infrastructure, workload modelling and time. Basic response-time checks are included. |
| E8 | Testing every catalogue item individually | The catalogue changes. Representative and dynamically discovered data will be used instead of exhaustive item-by-item checks. |

These exclusions do not mean the excluded areas are defect-free; they are outside this test effort.

## 3. Assumptions

The following assumptions will be used to design tests until the product owner confirms or changes them. They must be reviewed against the product owner's answers tomorrow.

| ID | Unclear point | Assumption to test against | Confirmation needed |
|---|---|---|---|
| A1 | Empty search | Clearing the search field should show all available products. | Confirm whether an empty search shows all products or no products. |
| A2 | Search matching | Product-name search should support partial matches and be case-insensitive. | Confirm matching rules and case handling. |
| A3 | Search fields | Search should match product names; searching descriptions is not assumed unless confirmed. | Confirm whether descriptions or other fields are included. |
| A4 | Parent categories | Selecting a parent category should include products in its subcategories. | Confirm category hierarchy behaviour. |
| A5 | Multiple categories | Only one category may be selected at a time unless multiple selection is confirmed. | Confirm single or multiple selection. |
| A6 | Price boundaries | Minimum and maximum prices are inclusive. | Confirm inclusive/exclusive boundaries. |
| A7 | Invalid price range | A minimum greater than the maximum should produce clear validation feedback and should not silently look like a valid empty result. | Confirm expected validation behaviour. |
| A8 | One-sided price range | A shopper should be able to set only a minimum or only a maximum price. | Confirm whether one-sided ranges are supported. |
| A9 | Sorting | Name and price sorting should support ascending and descending directions. | Confirm supported fields and directions. |
| A10 | Combined controls | Search, category, price and sort should work together without unexpectedly clearing other selected criteria. | Confirm interaction and reset rules. |
| A11 | Pagination | Sorting should be applied to the complete matching result set before pagination. | Confirm sorting/pagination behaviour. |
| A12 | Performance | Search, filtering and sorting should complete within two seconds under normal test conditions. This is a provisional target, not an agreed service-level objective. | Agree a measurable response-time target and conditions. |
| A13 | Empty results | The UI should clearly explain when no products match the selected criteria. | Confirm required empty-state message and recovery actions. |
| A14 | UI/API consistency | UI results should correspond to the API results for equivalent criteria, accounting for pagination and presentation. | Confirm the intended endpoint and API responsibilities. |
| A15 | Catalogue changes | Tests should retrieve current products and category identifiers dynamically rather than rely on fixed values. | Confirm expected catalogue refresh/caching behaviour. |
| A16 | Equal sort values | Products with equal names or prices should remain consistently ordered, using a stable secondary order if one is defined. | Confirm tie-breaking rule, if required. |

The current exploration showed that `/products/search` and `/products` behave differently for sorting and price-range parameters. This is an observation to investigate, not an assumption that either endpoint is correct. The product owner/API contract must clarify the intended endpoint responsibilities.

## 4. Risks

Likelihood and impact use the following scale: **Low** = unlikely/minor inconvenience; **Medium** = could reasonably happen/noticeable disruption; **High** = likely/major customer or business problem. Ratings are preliminary qualitative assessments based on the brief and exploration, not measured production probabilities.

| Rank | Risk | Likelihood | Impact | Why it matters | Test idea |
|---:|---|---|---|---|---|
| 1 | Price filtering returns products outside the selected range. | High | High | Shoppers may see products outside their budget, reducing trust and potentially losing sales. | Apply ranges and verify every result is within both boundaries. |
| 2 | Search returns irrelevant or incomplete products. | Medium | High | Shoppers may not find products they want, causing missed sales. | Test exact, partial, mixed-case and unmatched terms; compare with current catalogue data. |
| 3 | Sorting displays products in the wrong order. | High | High | Shoppers may make decisions using misleading price or name ordering. | Verify ascending and descending order across all matching results. |
| 4 | Search, filters and sorting fail when combined. | High | High | A shopper may receive incorrect results after applying multiple controls. | Combine search, category, price and sorting and verify each constraint. |
| 5 | UI and API return inconsistent results. | Medium | High | The application may display incorrect or incomplete product information. | Compare UI results with the corresponding API response for identical criteria. |
| 6 | Pagination and sorting produce missing, duplicated or locally sorted results. | Medium | High | Shoppers may miss relevant or cheaper products. | Verify global ordering and uniqueness across pages. |
| 7 | Search/filter/sort responses are too slow. | Medium | High | Slow interactions can frustrate shoppers and contribute to abandonment. | Measure representative response times against the agreed threshold. |
| 8 | Parent-category selection excludes subcategory products unexpectedly. | Medium | Medium | Shoppers may miss products they expect under a broad category. | Compare parent-category results with descendant-category products. |
| 9 | Invalid price ranges have no clear validation feedback. | Medium | Medium | Shoppers may not understand why no products appear. | Enter minimum greater than maximum and inspect feedback. |
| 10 | Empty search returns an unexpected result state. | Medium | Medium | Shoppers may think the catalogue is empty or the application is broken. | Clear the search field and verify the agreed behaviour. |
| 11 | Dynamic catalogue changes break tests or cause stale results. | High | Medium | Hard-coded IDs/counts create brittle tests and unreliable QA results. | Discover current products and categories at runtime. |
| 12 | Results and filter controls are difficult to understand or reset. | Medium | Medium | Shoppers may struggle to understand or recover from their selected criteria. | Check active-filter labels, result counts, empty state and reset behaviour. |

Testing will start with the highest-ranked risks. Lower-ranked usability checks will be completed after the core search, filtering, sorting and combined-flow checks.

## 5. Scenarios

**Source labels:**  
- **Brief** – explicit requirement in the capstone brief.  
- **Product owner answer** – expected behaviour to be confirmed tomorrow; update this plan when received.  
- **API documentation** – documented API contract.  
- **Assumption A#** – provisional expected behaviour listed in Section 3.

| ID | Scenario | Steps | Expected result | Source of expected result | Type | Automate? |
|---|---|---|---|---|---|---|
| TS-01 | Filter products by a valid price range (positive). | 1. Retrieve current products. 2. Choose a valid minimum and maximum. 3. Apply the range. 4. Inspect every result price. | Every returned product has a price within the selected range; no out-of-range product is returned. | Brief; Assumption A6 | API + UI | Yes |
| TS-02 | Include products exactly at both price boundaries (boundary). | 1. Dynamically identify products with known prices. 2. Set the range to include a product's exact price as the minimum and maximum boundary. 3. Apply the filter. | Products priced exactly at either boundary are included. | Assumption A6; product owner answer if clarified | API + UI | Yes |
| TS-03 | Exclude products immediately below and above the price range (negative/boundary). | 1. Identify products just below, within and just above a chosen range. 2. Apply the range. 3. Inspect returned prices. | Only products within the range are returned; products below and above it are excluded. | Brief; Assumption A6 | API + UI | Yes |
| TS-04 | Reject or clearly handle a minimum price greater than the maximum (negative). | 1. Enter a minimum greater than the maximum. 2. Apply the filter. 3. Inspect the UI/API response and feedback. | The invalid range is clearly rejected or explained; it is not silently presented as an ordinary valid search with zero matches. | Assumption A7; product owner answer | API + UI | Yes |
| TS-05 | Apply minimum-only and maximum-only price filters (boundary/positive). | 1. Apply a minimum without a maximum. 2. Record results. 3. Apply a maximum without a minimum. 4. Record results. | Each one-sided range returns products satisfying the specified bound, if one-sided filtering is supported. | Assumption A8; product owner answer | API + UI | Yes, after confirmation |
| TS-06 | Search using a valid exact product name (positive). | 1. Retrieve a current product name from the catalogue. 2. Search for that name. 3. Compare results with the catalogue. | Matching product(s) are returned and unrelated products are excluded. | Brief; Assumption A2 | API + UI | Yes |
| TS-07 | Search using a partial product name (positive). | 1. Select a current product name. 2. Search using a distinctive substring. 3. Inspect matching products. | Products matching the supported partial-name rule are returned. | Assumption A2; product owner answer | API + UI | Yes |
| TS-08 | Search using different letter casing (positive/boundary). | 1. Search for a term in lowercase. 2. Repeat in uppercase and mixed case. 3. Compare result sets. | Equivalent searches return equivalent results if search is case-insensitive. | Assumption A2; product owner answer | API + UI | Yes |
| TS-09 | Search for a term with no matching products (negative). | 1. Use a distinctive term confirmed not to exist in the current catalogue. 2. Search. | No products are returned and the UI displays the agreed no-results feedback. | Brief; Assumption A13 | API + UI | Yes |
| TS-10 | Clear the search field (boundary). | 1. Search for a term that returns products. 2. Clear the search field. 3. Observe the result list. | The agreed empty-search behaviour occurs; under A1, the full current catalogue is displayed. | Assumption A1; product owner answer | UI + API | Yes |
| TS-11 | Search a product description rather than its name (negative/coverage). | 1. Identify a word present in a product description but not its name. 2. Search for that word. 3. Inspect results. | Results follow the product owner's confirmed searchable-field rule. | Product owner answer; Assumption A3 | API + UI | Yes, after confirmation |
| TS-12 | Filter by a valid category (positive). | 1. Retrieve current categories and IDs. 2. Select a category. 3. Verify every returned product's category association. | All returned products belong to the selected category and products outside it are excluded. | Brief; API documentation | API + UI | Yes |
| TS-13 | Select a parent category with products in subcategories (positive/edge). | 1. Retrieve the current category tree. 2. Identify a parent and its descendants. 3. Select the parent. 4. Compare results with descendant-category products. | Results include the parent and descendant products if that is the confirmed rule. | Assumption A4; product owner answer | API + UI | Yes, after confirmation |
| TS-14 | Select a category with no matching products (negative). | 1. Dynamically identify an available category with no products, if one exists, or use an agreed valid empty category. 2. Apply it. | An empty result is shown with clear feedback; no unrelated products appear. | Brief; Assumption A13 | API + UI | Yes, if suitable data exists |
| TS-15 | Select multiple categories (positive/edge). | 1. Attempt to select two categories. 2. Inspect selected controls and results. 3. Compare results with the confirmed selection rule. | The UI and API follow the agreed single- or multiple-category behaviour. | Product owner answer; Assumption A5 | UI + API | Yes, after confirmation |
| TS-16 | Sort products by name ascending (positive). | 1. Retrieve the full matching result set. 2. Sort by name ascending. 3. Compare adjacent product names. | Products are in the agreed A-to-Z order across the complete result set. | Brief; Assumption A9 | API + UI | Yes |
| TS-17 | Sort products by name descending (positive). | 1. Retrieve the full matching result set. 2. Sort by name descending. 3. Compare adjacent product names. | Products are in the agreed Z-to-A order across the complete result set. | Assumption A9; product owner answer | API + UI | Yes |
| TS-18 | Sort products by price ascending (positive). | 1. Retrieve the full matching result set. 2. Sort by price ascending. 3. Compare adjacent numeric prices. | Prices are in non-decreasing order across the complete result set. | Brief; Assumption A9 | API + UI | Yes |
| TS-19 | Sort products by price descending (positive). | 1. Retrieve the full matching result set. 2. Sort by price descending. 3. Compare adjacent numeric prices. | Prices are in non-increasing order across the complete result set. | Assumption A9; product owner answer | API + UI | Yes |
| TS-20 | Sort products with equal names or prices (edge). | 1. Dynamically find equal sort values if available. 2. Sort the results. 3. Repeat the request and compare ordering. | Equal values are handled consistently according to the agreed tie-breaking rule; no records are lost. | Assumption A16; product owner answer | API + UI | Yes, if suitable data exists |
| TS-21 | Combine search, category and price filters (integration). | 1. Search for a current product term. 2. Apply a category. 3. Apply a price range. 4. Verify every returned product against all criteria. | Every result satisfies the search, category and price constraints simultaneously. | Brief; Assumption A10 | API + UI | Yes |
| TS-22 | Apply sorting after search and filters (integration). | 1. Apply a search term, category and price range. 2. Sort the remaining results. 3. Verify both membership and order. | The same filtered result set is correctly sorted; applying sort does not remove the other criteria. | Brief; Assumption A10 | API + UI | Yes |
| TS-23 | Change one filter while other criteria are active (integration). | 1. Apply search and category. 2. Add a price range. 3. Change the category or price range. 4. Inspect all active criteria. | Other criteria remain or reset exactly as specified by the product owner; no stale results remain. | Product owner answer; Assumption A10 | UI + API | Yes |
| TS-24 | Compare UI search results with API search results (consistency). | 1. Search the UI using a selected term. 2. Capture the actual request and response. 3. Execute the equivalent documented API request. 4. Compare product identities and pagination. | UI and API represent the same matching result set for equivalent criteria, allowing for presentation and pagination differences. | Brief; Assumption A14; confirmed API contract | API + UI | Yes |
| TS-25 | Verify intended behaviour of `/products` and `/products/search` (API contract). | 1. Send equivalent search requests to both endpoints. 2. Add the same sort and price parameters where supported. 3. Compare status, response and result data. | Each endpoint behaves according to its documented and product-owner-confirmed responsibility. Any unsupported or inconsistent parameter use is recorded. | API documentation; product owner answer | API | Yes |
| TS-26 | Verify sorting across pages (pagination). | 1. Request page 1 and subsequent pages with the same sort. 2. Combine results in page order. 3. Check global ordering and duplicate identities. | The complete result set is globally sorted, with no unexpected duplicates or missing records between pages. | Assumption A11; product owner answer; API documentation | API + UI | Yes |
| TS-27 | Verify page boundaries and final page (boundary). | 1. Retrieve the current total and page size. 2. Request the first page, a middle page and the final page. 3. Check records and page metadata. | Pages contain the expected current records; the final page handles the remaining records correctly. | API documentation; confirmed API contract | API | Yes |
| TS-28 | Measure search, filtering and sorting response times (performance). | 1. Run representative requests under recorded normal conditions. 2. Capture response durations. 3. Compare with the agreed target. | Each operation meets the product-owner-approved response-time threshold. The provisional two-second assumption is used only until a target is agreed. | Product owner answer; Assumption A12 | API + UI | Yes |
| TS-29 | Verify no-results and active-filter feedback (usability). | 1. Apply criteria that return no products. 2. Inspect the message and active filters. 3. Clear one filter and then reset all filters. | The UI explains the empty result and makes it clear how to recover; active filters and reset behaviour match the confirmed requirements. | Assumption A13; product owner answer | UI | Yes |
| TS-30 | Verify dynamic product and category discovery (test reliability). | 1. Retrieve the current product list and category tree at test runtime. 2. Select valid current data. 3. Run tests without fixed IDs or fixed total counts. | Tests use current catalogue data and do not fail merely because product counts or category IDs change. | Brief; API documentation | API + UI | Yes |

**Scenario notes:**
- The brief explicitly requires product-name search, category and price filtering, sorting by name and price, and accurate, quick, understandable results.
- Where the brief does not define exact behaviour, the expected result is tied to a named assumption or the product owner's answer.
- The live behaviour observed during exploration is useful evidence for investigation, but it is not itself the source of the expected result.
- If a scenario depends on data that is not present in the current catalogue (for example, equal prices or an empty category), record it as blocked/not applicable rather than inventing test data.
- Confirm the exact parameter syntax and supported values in Swagger before implementing API automation. In particular, the exploration found that `/products` accepts `q` although it is not listed in the documentation, while `/products/search` appeared to ignore sorting and price-range parameters.

## 6. Test Data and Environment

### Environment

| Item | Details |
|---|---|
| UI under test | Live Toolshop website: `https://practicesoftwaretesting.com/` |
| API under test | Toolshop API: `https://api.practicesoftwaretesting.com/` |
| API documentation | `https://api.practicesoftwaretesting.com/api/documentation` |
| Automation language | TypeScript |
| UI automation | Playwright |
| API automation | Playwright API request or the agreed TypeScript HTTP client |
| Browser | Chromium, using the agreed local test setup |
| Test management/evidence | Test plan, automated test output, screenshots, request/response evidence and defect reports in the capstone repository |

### Data required

- Current product names and product records retrieved at runtime.
- Current category list and category hierarchy retrieved at runtime.
- Current category IDs looked up from category names rather than hard-coded.
- Product prices suitable for testing normal ranges, exact boundaries and out-of-range values.
- Search terms derived from current product names for exact, partial and case-variation checks.
- A distinctive search term that has no match in the current catalogue.
- Products with equal prices or names if such records exist.
- A category with descendants and, if available, a category with no products.
- Enough records to test more than one page.

### Test-data rules

1. Do not hard-code product counts, product IDs or category IDs.
2. Fetch current catalogue and category data at runtime.
3. Derive expected results from the current data and the confirmed requirement, not from a fixed list copied from one day's catalogue.
4. Record the data and request used for each failure so the result can be reproduced.
5. Avoid changing live product data. Use read-only requests and non-destructive UI/API operations.
6. Record the date/time of execution because the catalogue may change during the test period.

### Environment limitations

The live application is being used as a stand-in for release 2.4 because no release candidate or source code is available. The final recommendation therefore depends on confirmation that the live site represents the release being assessed. Results may also be affected by live catalogue changes, network conditions or concurrent users.

## 7. Release Criteria

The QA recommendation will be based on the agreed requirements, risk severity, test results, open defects and the representativeness of the live environment.

### Ship

Recommend **Ship** only when:

- All high-priority scenarios have been executed and passed.
- Search returns the correct matching products.
- Category and price filters return only products that meet the confirmed criteria.
- Name and price sorting work in all required directions.
- Combined search, filtering and sorting work correctly.
- UI and API results are consistent for equivalent criteria.
- Pagination does not cause missing, duplicated or incorrectly ordered results.
- No open critical or high-severity defects remain.
- Performance meets the agreed response-time target.
- The live site is confirmed to represent release 2.4.
- Test evidence is complete and the remaining risks are acceptable.

### Ship with known risks

Recommend **Ship with known risks** only when:

- All critical customer journeys and high-priority scenarios pass.
- No open critical defect remains.
- Any remaining defects have been documented with impact, likelihood, evidence and workarounds where available.
- The product owner explicitly accepts the remaining risks.
- The affected functionality is limited or has a reasonable workaround.
- The live-site/release-representativeness limitation is clearly disclosed.
- There is an agreed follow-up owner and plan for unresolved issues.

Examples might include a minor usability issue or a non-blocking behaviour that the product owner has explicitly accepted. Incorrect price filtering or materially incorrect search results should not be treated as minor known risks.

### Hold

Recommend **Hold** if any of the following applies:

- A critical or high-impact defect causes shoppers to see materially incorrect products or prices.
- Price filtering includes products outside the selected range.
- Search results are materially incomplete or irrelevant.
- Required sorting is incorrect or combined search/filter/sort operations produce wrong results.
- UI and API inconsistencies cause incorrect customer-visible results.
- Pagination causes products to be omitted, duplicated or materially misordered.
- Performance fails the agreed threshold in a way that materially harms the shopping experience.
- High-priority scenarios remain untested or their results are inconclusive.
- The product owner has not accepted a material known risk.
- There is insufficient confidence that the live site represents release 2.4 and no conditional basis for a safe recommendation can be established.

### Release recommendation limitation

Because the live Toolshop site is standing in for release 2.4, this recommendation is conditional on the product owner or release team confirming that the tested live implementation matches the release under review. If that cannot be confirmed, QA will state the limitation and make a conditional recommendation rather than claim that a release candidate was tested.
