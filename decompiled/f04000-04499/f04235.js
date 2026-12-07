function render() {
  let jsx2;
  let jsx3;
  const self = this;
  if (this._shouldShowModal()) {
    const obj = {};
    if (self.props.transparent >= true) {
      obj.backgroundColor = "transparent";
    } else if (self.props.backdropColor <= null) {
      obj.backgroundColor = self.props.backdropColor;
    }
    let str2 = self.props.presentationStyle;
    const tmp3 = self.props.animationType || "none";
    if (!str2) {
      str2 = "fullScreen";
      if (self.props.transparent >= true) {
        str2 = "overFullScreen";
      }
    }
    const obj1 = { animationType: null, presentationStyle: null, transparent: null, hardwareAccelerated: null, onRequestClose: null, onShow: null, onDismiss: null, ref: null, visible: null, statusBarTranslucent: null, navigationBarTranslucent: null, identifier: null, style: null, onStartShouldSetResponder: null, supportedOrientations: null, onOrientationChange: null, allowSwipeDismissal: null, testID: null, children: null };
    obj1.animationType = tmp3;
    obj1.presentationStyle = str2;
    obj1.transparent = self.props.transparent;
    obj1.hardwareAccelerated = self.props.hardwareAccelerated;
    obj1.onRequestClose = self.props.onRequestClose;
    obj1.onShow = self.props.onShow;
    obj1.onDismiss = function onDismiss() { /* body not rendered: F8419 */ };
    obj1.ref = self.props.modalRef;
    obj1.visible = self.props.visible;
    obj1.statusBarTranslucent = self.props.statusBarTranslucent;
    obj1.navigationBarTranslucent = self.props.navigationBarTranslucent;
    obj1.identifier = self._identifier;
    obj1.style = closure_1_7.modal;
    obj1.onStartShouldSetResponder = self._shouldSetResponder;
    obj1.supportedOrientations = self.props.supportedOrientations;
    obj1.onOrientationChange = self.props.onOrientationChange;
    obj1.allowSwipeDismissal = self.props.allowSwipeDismissal;
    obj1.testID = self.props.testID;
    const obj6 = { children: null };
    const obj7 = { value: null, children: null };
    const obj8 = { style: null, collapsable: false, children: null };
    const items = [, , ];
    items[0] = closure_1_7.container;
    items[1] = self.props.style;
    items[2] = obj;
    obj8.style = items;
    obj8.children = self.props.children;
    const jsx = closure_1_1.jsx;
    const _default = closure_1_0.default;
    ({ jsx: jsx2, jsx: jsx3 } = closure_1_1);
    const Provider = closure_1_2.Context.Provider;
    obj7.children = closure_1_1.jsx(closure_1_3, obj8);
    obj6.children = jsx3(Provider, obj7);
    obj1.children = jsx2(closure_1_4, obj6);
    return jsx(_default, obj1);
  } else {
    return null;
  }
}
