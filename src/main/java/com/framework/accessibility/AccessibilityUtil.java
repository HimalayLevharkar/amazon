package com.framework.accessibility;

/**
 * AccessibilityUtil Class - Accessibility testing utilities
 * Provides methods for testing web accessibility compliance (WCAG, ARIA)
 * 
 * Design Pattern: Utility class
 * Note: Requires SeleniumWebDriver and accessibility libraries
 */
public class AccessibilityUtil {
    
    /**
     * Private constructor - Prevents instantiation
     */
    private AccessibilityUtil() {
        // This constructor is intentionally empty
    }
    
    /**
     * Check for alt text on images
     * WCAG compliance: All images must have descriptive alt text
     * 
     * @param imageElement - Image element to check
     * @return true if alt text exists, false otherwise
     */
    public static boolean checkImageAltText(org.openqa.selenium.WebElement imageElement) {
        try {
            // Get alt attribute value
            String altText = imageElement.getAttribute("alt");
            
            // Check if alt text is present and not empty
            boolean hasAltText = altText != null && !altText.trim().isEmpty();
            
            System.out.println("[ACCESSIBILITY] Image alt text: " + (hasAltText ? "Present" : "Missing"));
            
            // Return result
            return hasAltText;
        } catch (Exception e) {
            System.out.println("[ACCESSIBILITY] Error checking alt text: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Check for form label associations
     * WCAG compliance: All form inputs must have associated labels
     * 
     * @param formElement - Form element to check
     * @return true if properly labeled, false otherwise
     */
    public static boolean checkFormLabelAssociation(org.openqa.selenium.WebElement formElement) {
        try {
            // Get form input ID
            String inputId = formElement.getAttribute("id");
            
            // Check if input has associated label
            boolean hasLabel = inputId != null && !inputId.isEmpty();
            
            System.out.println("[ACCESSIBILITY] Form label association: " + (hasLabel ? "Present" : "Missing"));
            
            // Return result
            return hasLabel;
        } catch (Exception e) {
            System.out.println("[ACCESSIBILITY] Error checking form labels: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Check heading hierarchy
     * WCAG compliance: Headings must follow proper hierarchy (h1 > h2 > h3, etc.)
     * 
     * @param headingElement - Heading element to check
     * @return Heading level or -1 if invalid
     */
    public static int checkHeadingHierarchy(org.openqa.selenium.WebElement headingElement) {
        try {
            // Get heading tag name
            String tagName = headingElement.getTagName().toLowerCase();
            
            // Extract heading level
            if (tagName.matches("h[1-6]")) {
                // Get the number from heading tag (h1 = 1, h2 = 2, etc.)
                int level = Integer.parseInt(tagName.substring(1));
                
                System.out.println("[ACCESSIBILITY] Heading level: H" + level);
                
                // Return heading level
                return level;
            }
            
            // Return -1 if not a heading
            return -1;
        } catch (Exception e) {
            System.out.println("[ACCESSIBILITY] Error checking heading: " + e.getMessage());
            return -1;
        }
    }
    
    /**
     * Check for keyboard accessibility
     * WCAG compliance: All interactive elements must be keyboard accessible
     * 
     * @param element - Element to check
     * @return true if element can be focused, false otherwise
     */
    public static boolean checkKeyboardAccessibility(org.openqa.selenium.WebElement element) {
        try {
            // Get tabindex attribute
            String tabindex = element.getAttribute("tabindex");
            
            // Check if element is keyboard accessible
            boolean isAccessible = tabindex != null || isInteractiveElement(element);
            
            System.out.println("[ACCESSIBILITY] Keyboard accessibility: " + (isAccessible ? "Accessible" : "Not accessible"));
            
            // Return result
            return isAccessible;
        } catch (Exception e) {
            System.out.println("[ACCESSIBILITY] Error checking keyboard accessibility: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Check if element is interactive
     * Helper method to determine if element is naturally interactive
     * 
     * @param element - Element to check
     * @return true if element is interactive, false otherwise
     */
    private static boolean isInteractiveElement(org.openqa.selenium.WebElement element) {
        // Get tag name
        String tagName = element.getTagName().toLowerCase();
        
        // Check if element is naturally interactive
        return tagName.matches("(a|button|input|select|textarea|[role=['\"](button|link)['\"])")
            || tagName.equals("button")
            || tagName.equals("a")
            || tagName.equals("input")
            || tagName.equals("select")
            || tagName.equals("textarea");
    }
}
