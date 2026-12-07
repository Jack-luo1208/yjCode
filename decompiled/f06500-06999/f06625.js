function StackToolbarMenuAction(arg0) {
  const toolbarPlacement = closure_1_5.useToolbarPlacement();
  let icon;
  if (typeof arg0.icon === "string") {
    icon = arg0.icon;
  }
  let icon1;
  if (typeof arg0.icon !== "string") {
    icon1 = arg0.icon;
  }
  const obj = {};
  const jsx = closure_1_2().jsx;
  const NativeToolbarMenuAction = closure_1_8.NativeToolbarMenuAction;
  HermesBuiltin.arraySpread(obj, arg0);
  obj.icon = icon;
  obj.source = icon1;
  ({ image: obj.image, iconRenderingMode: obj.imageRenderingMode } = arg0);
  return jsx(NativeToolbarMenuAction, obj);
}
