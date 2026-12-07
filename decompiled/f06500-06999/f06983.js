function LinkAppleZoomImpl(arg0) {
  const children = arg0.children;
  const alignmentRect = arg0.alignmentRect;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0, alignmentRect: 0 }));
  closure_129_0 = undefined;
  closure_129_1 = undefined;
  const useResult = closure_1_3().use(closure_1_7.ZoomTransitionSourceContext);
  if (useResult) {
    const addSource = useResult.addSource;
    closure_129_0 = addSource;
    const removeSource = useResult.removeSource;
    closure_129_1 = removeSource;
    const identifier = useResult.identifier;
    const items = [, ];
    items[0] = addSource;
    items[1] = removeSource;
    const effect = closure_1_3().useEffect(() => { /* body not rendered: F9659 */ }, items);
    const Children = closure_1_3().Children;
    const tmp10 = Children.count(children) > 1;
    const items1 = [];
    items1[0] = tmp10;
    const effect1 = closure_1_3().useEffect(() => { /* body not rendered: F9660 */ }, items1);
    if (tmp10) {
      return null;
    } else {
      const obj = { identifier: null, alignment: null, animateAspectRatioChange: true, children: null };
      obj.identifier = identifier;
      obj.alignment = alignmentRect;
      const jsx = closure_1_2().jsx;
      const LinkZoomTransitionSource = closure_1_5.LinkZoomTransitionSource;
      const obj1 = {};
      const jsx2 = closure_1_2().jsx;
      const Slot = closure_1_4.Slot;
      HermesBuiltin.arraySpread(obj1, arraySpreadResult);
      obj1.children = children;
      obj.children = jsx2(Slot, obj1);
      return jsx(LinkZoomTransitionSource, obj);
    }
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("[expo-router] Link.ZoomTransitionSource must be used within a Link");
    throw error;
  }
}
