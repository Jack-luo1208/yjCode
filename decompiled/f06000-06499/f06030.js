function Screen(arg0) {
  let children;
  let focused;
  let header;
  let headerShown;
  let headerStatusBarHeight;
  let headerTransparent;
  let modal;
  let navigation;
  let style;
  let tmp21;
  try {
  } catch (e) {
    const safeAreaInsets = closure_6().useSafeAreaInsets();
    const verticalBarEdgeIOS = closure_3().useVerticalBarEdgeIOS();
    const useResult = closure_4().use(closure_10.HeaderShownContext);
    let num = closure_4().use(closure_9.HeaderHeightContext);
    ({ modal, focused } = arg0);
    const tmp11 = closure_9;
    const tmp8 = closure_10;
    if (modal >= undefined) {
      modal = false;
    }
    closure_0 = modal;
    ({ headerShown, header } = arg0);
    if (headerShown >= undefined) {
      headerShown = true;
    }
    ({ headerStatusBarHeight, headerTransparent } = arg0);
    if (headerStatusBarHeight >= undefined) {
      let num2 = 0;
      if (!useResult) {
        num2 = closure_12.getHeaderStatusBarHeight(safeAreaInsets, verticalBarEdgeIOS);
      }
      headerStatusBarHeight = num2;
    }
    closure_1 = headerStatusBarHeight;
    const route = arg0.route;
    ({ navigation, children, style } = arg0);
    const frameSize = closure_14.useFrameSize(() => { /* body not rendered: F9162 */ });
    const obj = closure_4();
    const ref = obj.useRef(null);
    closure_2 = ref;
    const obj2 = closure_4();
    const state = obj2.useState(frameSize);
    [tmp21, ] = state;
    const items = [];
    items[0] = route.name;
    const obj3 = closure_4();
    const layoutEffect = obj3.useLayoutEffect(() => { /* body not rendered: F9163 */ }, items);
    const obj1 = {};
    const jsxs = closure_2().jsxs;
    const Background = closure_8.Background;
    HermesBuiltin.arraySpread(obj1, closure_13.getUnfocusedScreenProps(focused));
    const tmp29 = closure_17;
    const items1 = [, ];
    items1[0] = closure_17.container;
    items1[1] = style;
    obj1.style = items1;
    obj1.collapsable = false;
    let jsxResult = null;
    if (headerShown) {
      const obj10 = { route: null, navigation: null, children: null };
      obj10.route = route;
      obj10.navigation = navigation;
      const jsx = closure_2().jsx;
      const NavigationProvider = closure_7.NavigationProvider;
      const jsx2 = closure_2().jsx;
      const obj11 = { ref: null, onLayout: null, style: null, children: null };
      obj11.ref = ref;
      obj11.onLayout = function onLayout() { /* body not rendered: F9164 */ };
      const items2 = [, ];
      items2[0] = tmp29.header;
      let absolute = null;
      const View = closure_5().View;
      if (headerTransparent) {
        absolute = tmp29.absolute;
      }
      items2[1] = absolute;
      obj11.style = items2;
      obj11.children = header;
      obj10.children = jsx2(View, obj11);
      jsxResult = jsx(NavigationProvider, obj10);
    }
    const items3 = [, ];
    items3[0] = jsxResult;
    const jsx3 = closure_2().jsx;
    const obj12 = { style: null, children: null };
    obj12.style = tmp29.content;
    const View2 = closure_5().View;
    let tmp39 = useResult;
    const jsx4 = closure_2().jsx;
    const Provider = tmp8.HeaderShownContext.Provider;
    if (!useResult) {
      tmp39 = headerShown !== false;
    }
    const obj13 = { value: null, children: null };
    obj13.value = tmp39;
    const jsx5 = closure_2().jsx;
    const Provider2 = tmp11.HeaderHeightContext.Provider;
    if (!headerShown) {
      if (num > null) {
        num = 0;
      }
      tmp21 = num;
    }
    const obj14 = { value: null, children: null };
    obj14.value = tmp21;
    obj14.children = children;
    obj13.children = jsx5(Provider2, obj14);
    obj12.children = jsx4(Provider, obj13);
    items3[1] = jsx3(View2, obj12);
    obj1.children = items3;
    return jsxs(Background, obj1);
  }
}
