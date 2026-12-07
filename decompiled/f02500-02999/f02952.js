function getCachedComponentWithDisplayName(arg0) {
  let value = closure_1_0.get(arg0);
  const obj = closure_1_0;
  if (!value) {
    class ComponentWithDisplayName {
      constructor(arg0) {
        return arg0.children;
      }
    }
    ComponentWithDisplayName.displayName = arg0;
    const result = obj.set(arg0, ComponentWithDisplayName);
    value = ComponentWithDisplayName;
  }
  return value;
}
