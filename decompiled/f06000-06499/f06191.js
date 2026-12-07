function convertOptionsIconToScreensPropsIcon(arg0) {
  const tmp2 = arg0;
  if (tmp2) {
    let renderingMode = arg0.renderingMode;
    if (renderingMode) {
      const obj = { tinting: null };
      obj.tinting = closure_1_2[arg0.renderingMode];
      renderingMode = obj;
    }
    if ("drawable" in arg0) {
      if (arg0.drawable) {
        const obj1 = { platform: "android", icon: null };
        const obj6 = { type: "drawableResource", name: null };
        obj6.name = arg0.drawable;
        HermesBuiltin.arraySpread(obj6, renderingMode);
        obj1.icon = obj6;
        return obj1;
      }
    }
    if ("src" in arg0) {
      if (arg0.src) {
        const obj7 = { platform: "android", icon: null };
        const obj8 = { type: "imageSource", imageSource: null };
        obj8.imageSource = arg0.src;
        HermesBuiltin.arraySpread(obj8, renderingMode);
        obj7.icon = obj8;
        return obj7;
      }
    }
  }
}
