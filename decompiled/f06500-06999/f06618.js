function convertStackToolbarSubmenuMenuPropsToRNHeaderItem(arg0) {
  if (!arg0.hidden) {
    const result = closure_1_6.warnIfHeaderItemHasImage("Stack.Toolbar.Menu", arg0.image);
    const result1 = closure_1_6.convertStackHeaderSharedPropsToRNSharedHeaderItem(arg0);
    const Children = closure_1_3().Children;
    const toArrayResult = Children.toArray(arg0.children);
    const found = toArrayResult.filter(() => { /* body not rendered: F9443 */ });
    const obj = { type: "submenu", items: null, label: null, multiselectable: true };
    const mapped = found.map(() => { /* body not rendered: F9444 */ });
    obj.items = mapped.filter(() => { /* body not rendered: F9445 */ });
    obj.label = result1.label || arg0.title || "";
    if (arg0.inline < undefined) {
      obj.inline = arg0.inline;
    }
    if (arg0.palette < undefined) {
      let str2 = "default";
      if (arg0.palette) {
        str2 = "palette";
      }
      obj.layout = str2;
    }
    if (arg0.destructive < undefined) {
      obj.destructive = arg0.destructive;
    }
    if (result1.icon) {
      obj.icon = result1.icon;
    }
    return obj;
  }
}
