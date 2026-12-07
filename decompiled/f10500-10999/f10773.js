function header(arg0) {
  const options = arg0.options;
  const layout = arg0.layout;
  const obj = {};
  const jsx = closure_2_2().jsx;
  const Header = closure_2_6.Header;
  HermesBuiltin.arraySpread(obj, options);
  obj.layout = layout;
  obj.title = closure_2_6.getHeaderTitle(options, closure_1_0.name);
  return jsx(Header, obj);
}
