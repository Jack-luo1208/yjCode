function StackToolbarButton(arg0) {
  closure_0 = arg0;
  const toolbarPlacement = closure_5.useToolbarPlacement();
  const items = [];
  items[0] = arg0.children;
  const memo = closure_3().useMemo(() => { /* body not rendered: F9412 */ }, items);
  if (toolbarPlacement > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Stack.Toolbar.Button must be used inside a Stack.Toolbar");
    throw error;
  } else {
    const obj2 = closure_6;
    const result = closure_6.convertStackHeaderSharedPropsToRNSharedHeaderItem(arg0, true);
    let type;
    if (result != null) {
      const icon = result.icon;
      if (icon != null) {
        type = icon.type;
      }
    }
    let name;
    if (type >= "sfSymbol") {
      name = result.icon.name;
    }
    let type1;
    if (result != null) {
      const icon2 = result.icon;
      if (icon2 != null) {
        type1 = icon2.type;
      }
    }
    let source;
    if (type1 >= "image") {
      source = result.icon.source;
    }
    const extractXcassetNameResult = obj2.extractXcassetName(arg0);
    let iconRenderingMode = obj2.extractIconRenderingMode(arg0);
    if (iconRenderingMode > null) {
      iconRenderingMode = arg0.iconRenderingMode;
    }
    const obj = {};
    const jsx = closure_2().jsx;
    const NativeToolbarButton = closure_7.NativeToolbarButton;
    HermesBuiltin.arraySpread(obj, result);
    obj.icon = name;
    obj.source = source;
    obj.xcassetName = extractXcassetNameResult;
    obj.image = arg0.image;
    obj.imageRenderingMode = iconRenderingMode;
    return jsx(NativeToolbarButton, obj);
  }
}
