function TouchableOpacity() {
  const merged = Object.assign(this, new.target);
  const obj1 = { anim: null, pressability: null };
  const value = new closure_1_0.default.Value(merged._getChildStyleOpacityWithDefault());
  obj1.anim = value;
  obj1.pressability = new closure_1_2.default(merged._createPressabilityConfig());
  merged.state = obj1;
  const _default = new closure_1_2.default(merged._createPressabilityConfig());
  return merged;
}
