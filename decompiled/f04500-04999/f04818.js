function SafeAreaProvider(arg0) {
  let children;
  let initialMetrics;
  let initialSafeAreaInsets;
  let ref;
  let style;
  let tmp11;
  let tmp13;
  let tmp17;
  ({ initialMetrics, initialSafeAreaInsets } = arg0);
  ({ children, style, ref } = arg0);
  closure_129_0 = undefined;
  closure_129_1 = undefined;
  closure_129_2 = undefined;
  closure_129_3 = undefined;
  closure_129_4 = undefined;
  const obj = closure_1_0;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0, initialMetrics: 0, initialSafeAreaInsets: 0, style: 0, ref: 0 }));
  const context = closure_1_0.useContext(closure_1_4);
  const context1 = closure_1_0.useContext(closure_1_5);
  let context2 = closure_1_0.useContext(closure_1_6);
  let insets1;
  const useState = closure_1_0.useState;
  const tmp3 = closure_1_4;
  const tmp5 = closure_1_5;
  const tmp7 = closure_1_6;
  if (initialMetrics != null) {
    insets1 = initialMetrics.insets;
  }
  if (insets1 > null) {
    insets1 = initialSafeAreaInsets;
  }
  if (insets1 > null) {
    insets1 = context;
  }
  if (insets1 > null) {
    insets1 = null;
  }
  const state = useState(insets1);
  [tmp11, ] = state;
  const useState2 = obj.useState;
  if (initialMetrics) {
    let insets = initialMetrics.verticalCornerAdaptedInsets;
    if (insets > null) {
      insets = initialMetrics.insets;
    }
    const obj1 = { vertical: null, horizontal: null };
    obj1.vertical = insets;
    let insets2 = initialMetrics.horizontalCornerAdaptedInsets;
    if (insets2 > null) {
      insets2 = initialMetrics.insets;
    }
    obj1.horizontal = insets2;
    context2 = obj1;
  } else if (initialSafeAreaInsets) {
    const obj10 = { vertical: null, horizontal: null };
    obj10.vertical = initialSafeAreaInsets;
    obj10.horizontal = initialSafeAreaInsets;
    context2 = obj10;
  }
  const state2 = useState2(context2);
  [tmp13, ] = state2;
  let frame;
  const useState3 = obj.useState;
  if (initialMetrics != null) {
    frame = initialMetrics.frame;
  }
  if (frame > null) {
    frame = context1;
  }
  if (frame > null) {
    const size = { x: 0, y: 0, width: null, height: null };
    const Dimensions = closure_1_1.Dimensions;
    size.width = Dimensions.get("window").width;
    const Dimensions2 = closure_1_1.Dimensions;
    size.height = Dimensions2.get("window").height;
    frame = size;
  }
  const state3 = useState3(frame);
  [tmp17, ] = state3;
  const items = [, ];
  items[0] = tmp13;
  items[1] = tmp11;
  const callback = obj.useCallback(() => { /* body not rendered: F8618 */ }, []);
  const obj5 = closure_1_3;
  const obj11 = { ref, style: null, onInsetsChange: callback };
  const items1 = [, ];
  items1[0] = closure_1_7.fill;
  items1[1] = style;
  obj11.style = items1;
  const memo = obj.useMemo(function() { /* body not rendered: F8619 */ }, items);
  const jsx = closure_1_3.jsx;
  const NativeSafeAreaProvider = closure_1_2.NativeSafeAreaProvider;
  HermesBuiltin.arraySpread(obj11, arraySpreadResult);
  let jsx2Result = null;
  if (tmp11 != null) {
    const obj12 = { value: null, children: null };
    obj12.value = tmp17;
    const obj13 = { value: null, children: null };
    obj13.value = tmp11;
    const obj14 = { value: null, children: null };
    obj14.value = memo;
    obj14.children = children;
    const jsx2 = obj5.jsx;
    const Provider = tmp5.Provider;
    const jsx3 = obj5.jsx;
    const Provider2 = tmp3.Provider;
    obj13.children = obj5.jsx(tmp7.Provider, obj14);
    obj12.children = jsx3(Provider2, obj13);
    jsx2Result = jsx2(Provider, obj12);
  }
  obj11.children = jsx2Result;
  return jsx(NativeSafeAreaProvider, obj11);
}
