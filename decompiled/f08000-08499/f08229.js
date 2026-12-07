function _defaultRenderScrollComponent(arg0) {
  const onRefresh = arg0.onRefresh;
  if (closure_1_0._isNestedWithSameOrientation()) {
    const onContentSizeChange = arg0.onContentSizeChange;
    const obj6 = {};
    const jsx3 = closure_2_17.jsx;
    const View = closure_2_15.View;
    const obj1 = {};
    HermesBuiltin.arraySpread(obj6, HermesBuiltin.arraySpread(obj1, arg0, Object.assign({ onContentSizeChange: 0 })));
    return jsx3(View, obj6);
  } else if (onRefresh) {
    let refreshControl;
    let str = arg0.refreshing;
    const refreshing = arg0.refreshing;
    const _JSON = JSON;
    const _default = closure_2_11.default;
    if (str > null) {
      str = "undefined";
    }
    const tmp10 = typeof refreshing === "boolean";
    _default(tmp10, `\`refreshing\` prop must be set as a boolean in order to use \`onRefresh\`, but got \`${stringify(str)}\``);
    const obj7 = {};
    const jsx2 = closure_2_17.jsx;
    const ScrollView2 = closure_2_15.ScrollView;
    HermesBuiltin.arraySpread(obj7, arg0);
    if (arg0.refreshControl > null) {
      const obj8 = { refreshing: null, onRefresh: null, progressViewOffset: null };
      obj8.refreshing = arg0.refreshing;
      obj8.onRefresh = onRefresh;
      obj8.progressViewOffset = arg0.progressViewOffset;
      refreshControl = closure_2_17.jsx(closure_2_15.RefreshControl, obj8);
    } else {
      refreshControl = arg0.refreshControl;
    }
    obj7.refreshControl = refreshControl;
    return jsx2(ScrollView2, obj7);
  } else {
    const obj = {};
    const jsx = closure_2_17.jsx;
    const ScrollView = closure_2_15.ScrollView;
    HermesBuiltin.arraySpread(obj, arg0);
    return jsx(ScrollView, obj);
  }
}
