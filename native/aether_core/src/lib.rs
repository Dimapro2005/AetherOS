//! Platform-independent logic for AetherOS.

/// Returns the core version for diagnostics and future JNI integration.
pub fn core_version() -> &'static str {
    "0.1.0"
}

/// Clamp a normalized UI setting to 0..=1. Non-finite values become zero.
pub fn normalize_setting(value: f32) -> f32 {
    if value.is_finite() { value.clamp(0.0, 1.0) } else { 0.0 }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn clamps_values() {
        assert_eq!(normalize_setting(1.5), 1.0);
        assert_eq!(normalize_setting(-0.2), 0.0);
        assert_eq!(normalize_setting(0.4), 0.4);
    }

    #[test]
    fn handles_nan() {
        assert_eq!(normalize_setting(f32::NAN), 0.0);
    }
}
