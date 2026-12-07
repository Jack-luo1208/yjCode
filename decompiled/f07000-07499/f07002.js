function LinkAppleZoomTarget(arg0) {
  const children = arg0.children;
  const Children = closure_1_3().Children;
  if (Children.count(children) > 1) {
    const _console = console;
    console.warn("[expo-router] Link.AppleZoomTarget only accepts a single child component. Please wrap multiple children in a View or another container component.");
    return null;
  } else {
    const identifier = closure_1_3().use(closure_1_5.ZoomTransitionTargetContext).identifier;
    if (identifier) {
      const obj = { identifier: null, children: null };
      obj.identifier = identifier;
      obj.children = children;
      return closure_1_2().jsx(closure_1_4.LinkZoomTransitionAlignmentRectDetector, obj);
    } else {
      return children;
    }
  }
}
