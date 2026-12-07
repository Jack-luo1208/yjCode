function Label(arg0) {
  const tintColor = arg0.tintColor;
  const style = arg0.style;
  const obj = { numberOfLines: 1 };
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ tintColor: 0, style: 0 }));
  const jsx = closure_1_2().jsx;
  const Text = closure_1_4.Text;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  const items = [, , ];
  items[0] = closure_1_6.label;
  let tmp4 = tintColor != null;
  if (tmp4) {
    const obj1 = { color: null };
    obj1.color = tintColor;
    tmp4 = obj1;
  }
  items[1] = tmp4;
  items[2] = style;
  obj.style = items;
  return jsx(Text, obj);
}
