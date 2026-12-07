module.exports = function f879(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _reactnative() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_12 = function convertTabPropsToOptions() {
  var arg0;

  let accessibilityLabel;
  let children;
  let contentStyle;
  let disableAutomaticContentInsets;
  let disableAutomaticSearchActivation;
  let disableIndicator;
  let disablePopToTop;
  let disableScrollToTop;
  let disableTransparentOnScrollEdge;
  let disabled;
  let hidden;
  let indicatorColor;
  let labelVisibilityMode;
  let prominent;
  let rippleColor;
  let role;
  let testID;
  let tmp32;
  let unstable_nativeProps;
  ({ prominent, disableAutomaticSearchActivation, unstable_nativeProps, disableTransparentOnScrollEdge, disabled, rippleColor, indicatorColor, disableIndicator, labelVisibilityMode, testID, accessibilityLabel } = arg0);
  let flag = arg1;
  ({ hidden, children, role, disablePopToTop, disableScrollToTop, disableAutomaticContentInsets, contentStyle } = arg0);
  if (arg1 >= undefined) {
    flag = false;
  }
  if (flag) {
    let obj46;
    let obj49;
    let obj51;
    let obj53;
    let obj55;
    let obj57;
    let obj59;
    let obj61;
    let obj63;
    let obj65;
    if (unstable_nativeProps) {
      const obj1 = { nativeProps: null };
      obj1.nativeProps = unstable_nativeProps;
      obj46 = obj1;
    } else {
      obj46 = {};
    }
    const obj47 = {};
    HermesBuiltin.arraySpread(obj47, obj46);
    if (disableTransparentOnScrollEdge < undefined) {
      const obj48 = { disableTransparentOnScrollEdge: null };
      obj48.disableTransparentOnScrollEdge = disableTransparentOnScrollEdge;
      obj49 = obj48;
    } else {
      obj49 = {};
    }
    HermesBuiltin.arraySpread(obj47, obj49);
    if (disableAutomaticSearchActivation < undefined) {
      const obj50 = { disableAutomaticSearchActivation: null };
      obj50.disableAutomaticSearchActivation = disableAutomaticSearchActivation;
      obj51 = obj50;
    } else {
      obj51 = {};
    }
    HermesBuiltin.arraySpread(obj47, obj51);
    if (disabled < undefined) {
      const obj52 = { disabled: null };
      obj52.disabled = disabled;
      obj53 = obj52;
    } else {
      obj53 = {};
    }
    HermesBuiltin.arraySpread(obj47, obj53);
    if (rippleColor < undefined) {
      const obj54 = { rippleColor: null };
      obj54.rippleColor = rippleColor;
      obj55 = obj54;
    } else {
      obj55 = {};
    }
    HermesBuiltin.arraySpread(obj47, obj55);
    if (indicatorColor < undefined) {
      const obj56 = { indicatorColor: null };
      obj56.indicatorColor = indicatorColor;
      obj57 = obj56;
    } else {
      obj57 = {};
    }
    HermesBuiltin.arraySpread(obj47, obj57);
    if (disableIndicator < undefined) {
      const obj58 = { disableIndicator: null };
      obj58.disableIndicator = disableIndicator;
      obj59 = obj58;
    } else {
      obj59 = {};
    }
    HermesBuiltin.arraySpread(obj47, obj59);
    if (labelVisibilityMode < undefined) {
      const obj60 = { labelVisibilityMode: null };
      obj60.labelVisibilityMode = labelVisibilityMode;
      obj61 = obj60;
    } else {
      obj61 = {};
    }
    HermesBuiltin.arraySpread(obj47, obj61);
    if (testID < undefined) {
      const obj62 = { tabBarItemTestID: null };
      obj62.tabBarItemTestID = testID;
      obj63 = obj62;
    } else {
      obj63 = {};
    }
    HermesBuiltin.arraySpread(obj47, obj63);
    if (accessibilityLabel < undefined) {
      const obj64 = { tabBarItemAccessibilityLabel: null };
      obj64.tabBarItemAccessibilityLabel = accessibilityLabel;
      obj65 = obj64;
    } else {
      obj65 = {};
    }
    HermesBuiltin.arraySpread(obj47, obj65);
    tmp32 = obj47;
  } else {
    let obj69;
    let obj71;
    let obj73;
    let obj75;
    let obj77;
    let obj79;
    let obj81;
    let obj83;
    let obj85;
    let obj87;
    const obj = { hidden: null, specialEffects: null, contentStyle: null, role: null };
    obj.hidden = hidden;
    const obj66 = { repeatedTabSelection: null };
    const obj67 = { popToRoot: null, scrollToTop: null };
    obj67.popToRoot = !disablePopToTop;
    obj67.scrollToTop = !disableScrollToTop;
    obj66.repeatedTabSelection = obj67;
    obj.specialEffects = obj66;
    obj.contentStyle = contentStyle;
    obj.role = role;
    if (prominent < undefined) {
      const obj68 = { prominent: null };
      obj68.prominent = prominent;
      obj69 = obj68;
    } else {
      obj69 = {};
    }
    HermesBuiltin.arraySpread(obj, obj69);
    obj.nativeProps = unstable_nativeProps;
    obj.disableAutomaticContentInsets = disableAutomaticContentInsets;
    if (disableTransparentOnScrollEdge < undefined) {
      const obj70 = { disableTransparentOnScrollEdge: null };
      obj70.disableTransparentOnScrollEdge = disableTransparentOnScrollEdge;
      obj71 = obj70;
    } else {
      obj71 = {};
    }
    HermesBuiltin.arraySpread(obj, obj71);
    if (disableAutomaticSearchActivation < undefined) {
      const obj72 = { disableAutomaticSearchActivation: null };
      obj72.disableAutomaticSearchActivation = disableAutomaticSearchActivation;
      obj73 = obj72;
    } else {
      obj73 = {};
    }
    HermesBuiltin.arraySpread(obj, obj73);
    if (disabled < undefined) {
      const obj74 = { disabled: null };
      obj74.disabled = disabled;
      obj75 = obj74;
    } else {
      obj75 = {};
    }
    HermesBuiltin.arraySpread(obj, obj75);
    if (rippleColor < undefined) {
      const obj76 = { rippleColor: null };
      obj76.rippleColor = rippleColor;
      obj77 = obj76;
    } else {
      obj77 = {};
    }
    HermesBuiltin.arraySpread(obj, obj77);
    if (indicatorColor < undefined) {
      const obj78 = { indicatorColor: null };
      obj78.indicatorColor = indicatorColor;
      obj79 = obj78;
    } else {
      obj79 = {};
    }
    HermesBuiltin.arraySpread(obj, obj79);
    if (disableIndicator < undefined) {
      const obj80 = { disableIndicator: null };
      obj80.disableIndicator = disableIndicator;
      obj81 = obj80;
    } else {
      obj81 = {};
    }
    HermesBuiltin.arraySpread(obj, obj81);
    if (labelVisibilityMode < undefined) {
      const obj82 = { labelVisibilityMode: null };
      obj82.labelVisibilityMode = labelVisibilityMode;
      obj83 = obj82;
    } else {
      obj83 = {};
    }
    HermesBuiltin.arraySpread(obj, obj83);
    if (testID < undefined) {
      const obj84 = { tabBarItemTestID: null };
      obj84.tabBarItemTestID = testID;
      obj85 = obj84;
    } else {
      obj85 = {};
    }
    HermesBuiltin.arraySpread(obj, obj85);
    if (accessibilityLabel < undefined) {
      const obj86 = { tabBarItemAccessibilityLabel: null };
      obj86.tabBarItemAccessibilityLabel = accessibilityLabel;
      obj87 = obj86;
    } else {
      obj87 = {};
    }
    HermesBuiltin.arraySpread(obj, obj87);
    tmp32 = obj;
  }
  const items = [, , ];
  ({ NativeTabsTriggerBadge: arr[0], NativeTabsTriggerLabel: arr[1], NativeTabsTriggerIcon: arr[2] } = closure_9);
  const result = closure_8.filterAllowedChildrenElements(children, items);
  const obj88 = {};
  const reduce = result.reduce;
  HermesBuiltin.arraySpread(obj88, tmp32);
  return reduce(() => {
  var arg0, arg1;

  const obj = closure_8;
  const tmp = closure_9;
  if (closure_8.isChildOfType(arg1, closure_9.NativeTabsTriggerBadge)) {
    const props2 = arg1.props;
    if (props2.children) {
      const _String = String;
      arg0.badgeValue = String(props2.children);
      arg0.selectedBadgeBackgroundColor = props2.selectedBackgroundColor;
    } else if (!props2.hidden) {
      arg0.badgeValue = " ";
    }
  } else if (obj.isChildOfType(arg1, tmp.NativeTabsTriggerLabel)) {
    const props = arg1.props;
    if (props.hidden) {
      arg0.title = "";
    } else {
      arg0.title = props.children;
      if (props.selectedStyle) {
        const StyleSheet = closure_3().StyleSheet;
        arg0.selectedLabelStyle = StyleSheet.flatten(props.selectedStyle);
      }
    }
  } else if (obj.isChildOfType(arg1, tmp.NativeTabsTriggerIcon)) {
    closure_10.appendIconOptions(arg0, arg1.props);
  }
  return arg0;

}, obj88);

};
  closure_13 = function isNativeTabTrigger() {
  var arg0, arg1;

  if (closure_8.isChildOfType(arg0, closure_11)) {
    if ("name" in arg0.props) {
      if (!arg0.props.name) {
        const _Error = Error;
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const error = new Error("<Trigger /> component in `default export` at `app" + arg1 + "/_layout` must have a `name` prop when used as a child of a Layout Route.");
        throw error;
      }
    }
    return true;
  } else {
    return false;
  }

};
  const obj = {};
  Object.defineProperty(obj, "NativeTabTrigger", { get: function NativeTabTrigger() {

  return closure_11;

}, set: undefined });
  Object.defineProperty(obj, "convertTabPropsToOptions", { get: function convertTabPropsToOptions() {

  return closure_12;

}, set: undefined });
  Object.defineProperty(obj, "isNativeTabTrigger", { get: function isNativeTabTrigger() {

  return closure_13;

}, set: undefined });
  for (const key10023 in obj) {
    let tmp3 = key10023;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10023).get;
    let definePropertyResult1 = defineProperty(exports, key10023, obj1);
    continue;
  }
  class NativeTabTriggerImpl {
    constructor(global) {
      closure_0 = global;
      closure_1 = closure_6.useRoute();
      closure_2 = closure_6.useNavigation();
      isPreview = closure_4.useIsPreview();
      closure_3 = isPreview;
      useResult = closure_2().use(closure_5.NavigatorTypeContext);
      closure_4 = useResult;
      items = [, , ];
      items[0] = global;
      items[1] = isPreview;
      items[2] = useResult;
      focusEffect = closure_7.useFocusEffect(closure_2().useCallback(() => { /* body not rendered: F9223 */ }, items));
      return null;
    }
  }
  closure_4 = require(878);
  closure_5 = require(637);
  closure_6 = require(633);
  closure_7 = require(879);
  closure_8 = require(883);
  const _module = require(884);
  closure_9 = _module;
  closure_10 = require(889);
  const obj4 = { Label: _module.NativeTabsTriggerLabel, Icon: _module.NativeTabsTriggerIcon, Badge: _module.NativeTabsTriggerBadge, VectorIcon: _module.NativeTabsTriggerVectorIcon };
  closure_11 = Object.assign(NativeTabTriggerImpl, obj4);
}
