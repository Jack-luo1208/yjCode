function appendIconOptions(arg0, arg1) {
  if ("drawable" in arg1) {
    if (arg1.drawable) {
      if ("md" in arg1) {
        const _console = console;
        console.warn("Both `md` and `drawable` props are provided to NativeTabs.Trigger.Icon. `drawable` will take precedence on Android platform.");
      }
      closure_1_1.applyIconStates(arg0, arg1.drawable, () => { /* body not rendered: F9244 */ }, arg1.renderingMode);
    }
    closure_1_1.applySelectedColor(arg0, arg1.selectedColor);
  }
  if ("md" in arg1) {
    if (arg1.md) {
      closure_1_1.applyIconStates(arg0, arg1.md, closure_1_0.convertMaterialIconNameToImageSource, arg1.renderingMode);
    }
  }
  if ("src" in arg1) {
    if (arg1.src) {
      closure_1_1.applyIconSrcOptions(arg0, arg1.src, arg1.renderingMode);
    }
  }
}
