function NavigationContainerInner(arg0) {
  let tmp15;
  let direction = arg0.direction;
  if (direction >= undefined) {
    const I18nManager = closure_1_4().I18nManager;
    let str = "ltr";
    if (I18nManager.getConstants().isRTL) {
      str = "rtl";
    }
    direction = str;
  }
  let DefaultTheme = arg0.theme;
  if (DefaultTheme >= undefined) {
    DefaultTheme = closure_1_7.DefaultTheme;
  }
  const linking = arg0.linking;
  closure_129_0 = linking;
  let fallback = arg0.fallback;
  if (fallback >= undefined) {
    fallback = null;
  }
  const ref = arg0.ref;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ direction: 0, theme: 0, linking: 0, fallback: 0, ref: 0 }));
  const _default = closure_1_3().default;
  const useResult = _default.use(closure_1_5.RouterConfigContext);
  let config;
  if (linking != null) {
    config = linking.config;
  }
  if (config) {
    closure_1_12.validatePathConfig(linking.config);
  }
  const _default2 = closure_1_3().default;
  const ref1 = _default2.useRef(null);
  const backButton = closure_1_10.useBackButton(ref1);
  const obj = { prefixes: [] };
  const useLinking = closure_1_11.useLinking;
  HermesBuiltin.arraySpread(obj, linking);
  const getInitialState = useLinking(ref1, obj).getInitialState;
  const items = [];
  items[0] = linking;
  const _default3 = closure_1_3().default;
  const memo = _default3.useMemo(() => { /* body not rendered: F9517 */ }, items);
  const _default4 = closure_1_3().default;
  const state = _default4.useState(getInitialState);
  [tmp15] = state;
  const jsx = closure_1_2().jsx;
  const obj1 = { fallback: null, children: null };
  const Suspense = closure_1_3().default.Suspense;
  obj1.fallback = closure_1_2().jsx(closure_1_7.ThemeProvider, { value: DefaultTheme, children: fallback });
  const obj6 = { value: direction, children: null };
  const jsx2 = closure_1_2().jsx;
  const Provider = closure_1_7.LocaleDirContext.Provider;
  const obj7 = { value: memo, children: null };
  const jsx3 = closure_1_2().jsx;
  const Provider2 = closure_1_7.LinkingContext.Provider;
  const obj8 = {};
  const jsx4 = closure_1_2().jsx;
  HermesBuiltin.arraySpread(obj8, arraySpreadResult);
  obj8.initialState = tmp15;
  obj8.linking = linking;
  obj8.theme = DefaultTheme;
  let routeNode;
  const tmp16 = closure_1_13;
  if (useResult != null) {
    routeNode = useResult.routeNode;
  }
  obj8.routeNode = routeNode;
  obj8.containerRef = ref1;
  obj8.ref = ref;
  obj7.children = jsx4(tmp16, obj8);
  obj6.children = jsx3(Provider2, obj7);
  obj1.children = jsx2(Provider, obj6);
  return jsx(Suspense, obj1);
}
