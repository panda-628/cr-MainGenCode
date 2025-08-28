Based on the provided domain description, computational requirements, and model, I'll generate Java code with the following key considerations:

1. **Class Structure Implementation**:
   - BuildingMaterial abstract class with Log, Brick, and Nail subclasses
   - Tool abstract class with Hammer and Saw subclasses
   - House class with bidirectional relationships to Carpenter
   - Carpenter class with tool composition and house assignment

2. **Key Methods & Bidirectional Relationships**:
   - House.createHouse(): Validates material ranges before instantiation
   - House.addCarpenter(): Ensures carpenter isn't already assigned
   - House.removeCarpenter(): Clears back-reference when removing
   - Material modification methods: Maintain valid ranges after operations
   - Daily labor cost calculation: Sums carpenter wages * 8 hours

3. **Special Handling**:
   - Collections returned as unmodifiable to protect invariants
   - Material operations use type-specific validation
   - Bidirectional updates synchronized in add/remove operations
   - Rounding to 2 decimals for financial calculation

4. **Javadoc Compliance**:
   - Detailed documentation for computational methods
   - @param, @return, and @throws tags included
   - Clear descriptions of pre/post conditions

Now implementing the Java code accordingly: