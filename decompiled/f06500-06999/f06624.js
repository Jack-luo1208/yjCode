function StackToolbarMenu(arg0) {
  closure_0 = arg0;
  if (closure_5.useToolbarPlacement() > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Stack.Toolbar.Menu must be used inside a Stack.Toolbar");
    throw error;
  } else {
    const items = [];
    items[0] = arg0.children;
    const obj2 = closure_6;
    const memo = closure_3().useMemo(() => { /* body not rendered: F9447 */ }, items);
    const result = closure_6.convertStackHeaderSharedPropsToRNSharedHeaderItem(arg0, true);
    let str2 = arg0.title;
    const firstChildOfType = closure_4.getFirstChildOfType(arg0.children, closure_7.StackToolbarLabel);
    let str;
    if (firstChildOfType != null) {
      str = firstChildOfType.props.children;
    }
    if (str > null) {
      str = str2;
    }
    if (str > null) {
      str = "";
    }
    if (str2 > null) {
      str2 = "";
    }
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
    const NativeToolbarMenu = closure_8.NativeToolbarMenu;
    HermesBuiltin.arraySpread(obj, arg0);
    obj.icon = name;
    obj.source = source;
    obj.xcassetName = extractXcassetNameResult;
    obj.image = arg0.image;
    obj.imageRenderingMode = iconRenderingMode;
    obj.label = str;
    obj.title = str2;
    let badge;
    if (result != null) {
      badge = result.badge;
    }
    obj.badge = badge;
    obj.children = memo;
    return jsx(NativeToolbarMenu, obj);
  }
}
