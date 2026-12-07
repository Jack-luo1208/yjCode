function convertStackToolbarViewPropsToRNHeaderItem(arg0) {
  let children;
  let hidesSharedBackground;
  if (!arg0.hidden) {
    ({ children, hidesSharedBackground } = arg0);
    if (!children) {
      const _console = console;
      console.warn("Stack.Toolbar.View requires a child element to render custom content in the toolbar.");
    }
    if (!children) {
      children = closure_1_2().jsx(closure_1_2().Fragment, {});
    }
    const obj = { type: "custom", element: null, hidesSharedBackground: null };
    obj.element = children;
    obj.hidesSharedBackground = hidesSharedBackground;
    return obj;
  }
}
