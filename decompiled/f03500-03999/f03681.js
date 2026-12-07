function __getNativeAnimationConfig() {
  const error = new Error("This animation type cannot be offloaded to native");
  throw error;
}
