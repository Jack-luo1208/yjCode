function render() {
  let onDrawerClose;
  let onDrawerOpen;
  let onDrawerStateChanged;
  const self = this;
  const props = this.props;
  let str = props.drawerBackgroundColor;
  if (str >= undefined) {
    str = "white";
  }
  ({ onDrawerStateChanged, onDrawerOpen, onDrawerClose } = props);
  const renderNavigationView = props.renderNavigationView;
  let jsxResult1 = self.props.statusBarBackgroundColor != null;
  const obj = closure_1_6;
  const tmp4 = closure_1_1;
  const obj1 = { style: null, pointerEvents: null, collapsable: false, children: null };
  const tmp5 = closure_1_8;
  const items = [, ];
  items[0] = closure_1_8.drawerSubview;
  items[1] = { width: self.props.drawerWidth, backgroundColor: str };
  obj1.style = items;
  let str2 = "none";
  const jsxs = closure_1_6.jsxs;
  const _default = closure_1_1.default;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, props, Object.assign({ drawerBackgroundColor: 0, onDrawerStateChanged: 0, renderNavigationView: 0, onDrawerOpen: 0, onDrawerClose: 0 }));
  if (self.state.drawerOpened) {
    str2 = "auto";
  }
  obj1.pointerEvents = str2;
  const items1 = [, ];
  items1[0] = renderNavigationView();
  let jsxResult = jsxResult1;
  if (jsxResult) {
    const obj8 = { style: null };
    obj8.style = tmp5.drawerStatusBar;
    jsxResult = obj.jsx(tmp4.default, obj8);
  }
  items1[1] = jsxResult;
  obj1.children = items1;
  const obj9 = { style: tmp5.mainSubview, collapsable: false, children: null };
  const jsxs2 = obj.jsxs;
  const _default2 = tmp4.default;
  const jsxsResult = jsxs(_default, obj1);
  if (jsxResult1) {
    const obj10 = { style: null };
    const items2 = [, ];
    items2[0] = tmp5.statusBar;
    const obj11 = { backgroundColor: null };
    obj11.backgroundColor = self.props.statusBarBackgroundColor;
    items2[1] = obj11;
    obj10.style = items2;
    jsxResult1 = obj.jsx(tmp4.default, obj10);
  }
  const items3 = [, ];
  items3[0] = jsxResult1;
  items3[1] = self.props.children;
  obj9.children = items3;
  const obj12 = {};
  const jsxs3 = obj.jsxs;
  const _default3 = closure_1_3.default;
  const jsxs2Result = jsxs2(_default2, obj9);
  HermesBuiltin.arraySpread(obj12, arraySpreadResult);
  obj12.ref = self._nativeRef;
  obj12.drawerBackgroundColor = str;
  obj12.drawerWidth = self.props.drawerWidth;
  obj12.drawerPosition = self.props.drawerPosition;
  obj12.drawerLockMode = self.props.drawerLockMode;
  const items4 = [, ];
  items4[0] = tmp5.base;
  items4[1] = self.props.style;
  obj12.style = items4;
  ({ _onDrawerSlide: obj7.onDrawerSlide, _onDrawerOpen: obj7.onDrawerOpen, _onDrawerClose: obj7.onDrawerClose, _onDrawerStateChanged: obj7.onDrawerStateChanged } = self);
  const items5 = [, ];
  items5[0] = jsxs2Result;
  items5[1] = jsxsResult;
  obj12.children = items5;
  return jsxs3(_default3, obj12);
}
