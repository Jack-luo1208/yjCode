function get() {
  const combined = "Accessing view manager configs directly off UIManager via UIManager['" + closure_1_0 + "'] ";
  warn(combined + "is no longer supported. Use UIManager.getViewManagerConfig('" + closure_1_0 + "') instead.");
  return closure_2_12.getViewManagerConfig(closure_1_0);
}
