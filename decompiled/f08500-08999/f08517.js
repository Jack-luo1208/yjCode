function NativeComponent() {
  const merged = Object.assign(this, new.target);
  merged.nativeRef = closure_2_1.createRef();
  merged.nativeTag = null;
  return merged;
}
