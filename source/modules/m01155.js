module.exports = function f1157(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.ConfirmSheet = function ConfirmSheet() {
  var arg0;

  let cancelLabel;
  let children;
  let confirmLabel;
  let destructive;
  let message;
  let onCancel;
  let t;
  let theme;
  let title;
  let visible;
  ({ message, cancelLabel, destructive } = arg0);
  ({ visible, title, confirmLabel } = arg0);
  if (destructive >= undefined) {
    destructive = false;
  }
  let flag = arg0.loading;
  if (flag >= undefined) {
    flag = false;
  }
  ({ onCancel, children } = arg0);
  const onConfirm = arg0.onConfirm;
  const app = closure_2.useApp();
  ({ theme, t } = app);
  const obj = closure_5;
  const tmp3 = closure_0;
  const obj1 = { visible, transparent: true, animationType: "slide", onRequestClose: onCancel, statusBarTranslucent: true, children: null };
  const obj15 = { behavior: "Animated", style: "Animated", children: "RNSScreenStackHeaderConfig" };
  const items = [, ];
  items[0] = closure_6.backdrop;
  items[1] = { backgroundColor: theme.colors.overlay };
  obj15.style = items;
  const obj16 = { style: closure_0.StyleSheet.absoluteFill, onPress: onCancel, accessibilityRole: "button", accessibilityLabel: null };
  let tResult = cancelLabel;
  const safeAreaInsets = closure_1.useSafeAreaInsets();
  const jsx = closure_5.jsx;
  const Modal = closure_0.Modal;
  const jsxs = closure_5.jsxs;
  const KeyboardAvoidingView = closure_0.KeyboardAvoidingView;
  const jsx2 = closure_5.jsx;
  const Pressable = closure_0.Pressable;
  if (cancelLabel > null) {
    tResult = t("common.cancel");
  }
  obj16.accessibilityLabel = tResult;
  const items1 = [, ];
  items1[0] = jsx2(Pressable, obj16);
  const obj17 = { accessibilityViewIsModal: true, style: null, children: null };
  const tmp5 = closure_3;
  const obj18 = { maxHeight: "90%", backgroundColor: theme.colors.surface, borderTopLeftRadius: closure_3.radius.sheet, borderTopRightRadius: closure_3.radius.sheet, paddingHorizontal: closure_3.space.xl, paddingTop: closure_3.space.md, paddingBottom: closure_3.space.xl + safeAreaInsets.bottom, gap: closure_3.space.md };
  obj17.style = obj18;
  const jsxs2 = obj.jsxs;
  const View = tmp3.View;
  const items2 = [, , , , ];
  const obj19 = { style: { alignSelf: "center", width: 38, height: 4, borderRadius: 2, backgroundColor: theme.colors.line, marginBottom: closure_3.space.xs } };
  items2[0] = obj.jsx(tmp3.View, obj19);
  const obj20 = { accessibilityRole: "header", style: { color: theme.colors.ink, fontSize: theme.font.h2, fontWeight: "700" }, children: title };
  items2[1] = obj.jsx(tmp3.Text, obj20);
  let jsxResult = null;
  if (message) {
    const obj21 = { style: null, children: null };
    const obj22 = { color: null, fontSize: null, lineHeight: 21 };
    obj22.color = theme.colors.ink2;
    obj22.fontSize = theme.font.body;
    obj21.style = obj22;
    obj21.children = message;
    jsxResult = obj.jsx(tmp3.Text, obj21);
  }
  items2[2] = jsxResult;
  let jsxResult1 = null;
  if (children) {
    const obj23 = { style: null, contentContainerStyle: null, keyboardShouldPersistTaps: "handled", showsVerticalScrollIndicator: false, children: null };
    obj23.style = { maxHeight: 300 };
    const obj24 = { gap: null };
    obj24.gap = tmp5.space.sm;
    obj23.contentContainerStyle = obj24;
    obj23.children = children;
    jsxResult1 = obj.jsx(tmp3.ScrollView, obj23);
  }
  items2[3] = jsxResult1;
  const obj25 = { style: { flexDirection: "row", gap: tmp5.space.md, marginTop: tmp5.space.sm }, children: null };
  const jsxs3 = obj.jsxs;
  const View2 = tmp3.View;
  const jsx3 = obj.jsx;
  const PrimaryButton = closure_4.PrimaryButton;
  const tmp8 = closure_4;
  if (cancelLabel > null) {
    cancelLabel = t("common.cancel");
  }
  const items3 = [, ];
  items3[0] = jsx3(PrimaryButton, { label: cancelLabel, onPress: onCancel, variant: "secondary", style: { flex: 1 } });
  const obj26 = { label: confirmLabel, onPress: onConfirm, variant: null, loading: null, style: null };
  let str3 = "primary";
  const jsx4 = obj.jsx;
  const PrimaryButton2 = tmp8.PrimaryButton;
  if (destructive) {
    str3 = "danger";
  }
  obj26.variant = str3;
  obj26.loading = flag;
  obj26.style = { flex: 1 };
  items3[1] = jsx4(PrimaryButton2, obj26);
  obj25.children = items3;
  items2[4] = jsxs3(View2, obj25);
  obj17.children = items2;
  items1[1] = jsxs2(View, obj17);
  obj15.children = items1;
  obj1.children = jsxs(KeyboardAvoidingView, obj15);
  return jsx(Modal, obj1);

};
  const _module = require(50);
  const _module1 = require(300);
  closure_0 = _module1;
  closure_1 = require(603);
  closure_2 = require(1119);
  closure_3 = require(1121);
  closure_4 = require(1156);
  closure_5 = require(227);
  const StyleSheet = _module1.StyleSheet;
  closure_6 = StyleSheet.create({ backdrop: { flex: 1, justifyContent: "flex-end" } });
}
