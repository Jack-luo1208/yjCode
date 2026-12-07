function appendStackScreenBackButtonPropsToOptions(arg0, arg1) {
  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  ({ children: obj.headerBackTitle, style: obj.headerBackTitleStyle, src: obj.headerBackImageSource, displayMode: obj.headerBackButtonDisplayMode, withMenu: obj.headerBackButtonMenuEnabled } = arg1);
  obj.headerBackVisible = !arg1.hidden;
  return obj;
}
