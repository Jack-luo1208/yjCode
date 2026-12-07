function TouchableNativeFeedback() {
  const merged = Object.assign(this, new.target);
  const obj1 = { pressability: null };
  obj1.pressability = new closure_1_0.default(merged._createPressabilityConfig());
  merged.state = obj1;
  const _default = new closure_1_0.default(merged._createPressabilityConfig());
  return merged;
}
