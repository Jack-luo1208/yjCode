module.exports = function f1159(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    class Notice {
      constructor(global) {
        str = global.tone;
        if (str >= undefined) {
          str = "info";
        }
        title = global.title;
        ({ message, action, children } = global);
        theme = closure_1_1.useApp().theme;
        colors = theme.colors;
        obj = { info: { bg: colors.brandSoft, fg: colors.ink, bar: colors.brand }, warn: { bg: colors.warnSoft, fg: colors.ink, bar: colors.warn }, risk: { bg: colors.riskSoft, fg: colors.ink, bar: colors.risk }, ok: { bg: colors.okSoft, fg: colors.ink, bar: colors.ok } };
        tmp = obj[str];
        obj2 = closure_1_4;
        tmp2 = closure_1_0;
        obj1 = { style: null, children: null };
        obj8 = { backgroundColor: tmp.bg, borderRadius: closure_1_2.radius.card, borderLeftWidth: 3, borderLeftColor: tmp.bar, paddingVertical: closure_1_2.space.md, paddingHorizontal: closure_1_2.space.lg, gap: closure_1_2.space.xs };
        obj1.style = obj8;
        jsxResult = null;
        jsxs = closure_1_4.jsxs;
        View = closure_1_0.View;
        if (title) {
          obj9 = { style: null, children: null };
          obj10 = { color: null, fontSize: null, fontWeight: "700" };
          obj10.color = tmp.fg;
          obj10.fontSize = theme.font.label;
          obj9.style = obj10;
          obj9.children = title;
          jsxResult = obj2.jsx(tmp2.Text, obj9);
        }
        items = [, , , ];
        items[0] = jsxResult;
        obj11 = { style: { color: theme.colors.ink2, fontSize: theme.font.caption, lineHeight: 19 }, children: message };
        items[1] = obj2.jsx(tmp2.Text, obj11);
        items[2] = children;
        items[3] = action;
        obj1.children = items;
        return jsxs(View, obj1);
      }
    }
    closure_5 = Notice;
  } catch (e) {
    const _Object = Object;
    class Notice {
      constructor(global) {
        str = global.tone;
        if (str >= undefined) {
          str = "info";
        }
        title = global.title;
        ({ message, action, children } = global);
        theme = closure_1_1.useApp().theme;
        colors = theme.colors;
        obj = { info: { bg: colors.brandSoft, fg: colors.ink, bar: colors.brand }, warn: { bg: colors.warnSoft, fg: colors.ink, bar: colors.warn }, risk: { bg: colors.riskSoft, fg: colors.ink, bar: colors.risk }, ok: { bg: colors.okSoft, fg: colors.ink, bar: colors.ok } };
        tmp = obj[str];
        obj2 = closure_1_4;
        tmp2 = closure_1_0;
        obj1 = { style: null, children: null };
        obj8 = { backgroundColor: tmp.bg, borderRadius: closure_1_2.radius.card, borderLeftWidth: 3, borderLeftColor: tmp.bar, paddingVertical: closure_1_2.space.md, paddingHorizontal: closure_1_2.space.lg, gap: closure_1_2.space.xs };
        obj1.style = obj8;
        jsxResult = null;
        jsxs = closure_1_4.jsxs;
        View = closure_1_0.View;
        if (title) {
          obj9 = { style: null, children: null };
          obj10 = { color: null, fontSize: null, fontWeight: "700" };
          obj10.color = tmp.fg;
          obj10.fontSize = theme.font.label;
          obj9.style = obj10;
          obj9.children = title;
          jsxResult = obj2.jsx(tmp2.Text, obj9);
        }
        items = [, , , ];
        items[0] = jsxResult;
        obj11 = { style: { color: theme.colors.ink2, fontSize: theme.font.caption, lineHeight: 19 }, children: message };
        items[1] = obj2.jsx(tmp2.Text, obj11);
        items[2] = children;
        items[3] = action;
        obj1.children = items;
        return jsxs(View, obj1);
      }
    }
    exports.EmptyState = function EmptyState() {
  var arg0;

  let actionLabel;
  let glyph;
  let hint;
  let onAction;
  ({ hint, actionLabel, onAction, glyph } = arg0);
  const title = arg0.title;
  if (glyph >= undefined) {
    glyph = "\u25C7";
  }
  const theme = closure_1.useApp().theme;
  const obj = closure_4;
  const obj1 = { style: { alignItems: "center", paddingVertical: closure_2.space.xxl, gap: closure_2.space.sm }, children: null };
  const obj10 = { style: { width: 44, height: 44, borderRadius: 22, alignItems: "center", justifyContent: "center", backgroundColor: theme.colors.surfaceAlt }, children: null };
  const jsxs = closure_4.jsxs;
  const View = closure_0.View;
  const jsx = closure_4.jsx;
  const View2 = closure_0.View;
  const obj11 = { style: { color: theme.colors.ink3, fontSize: theme.font.h2 }, children: glyph };
  obj10.children = closure_4.jsx(closure_0.Text, obj11);
  const items = [, , , ];
  items[0] = jsx(View2, obj10);
  const obj12 = { style: { color: theme.colors.ink, fontSize: theme.font.body, fontWeight: "700", textAlign: "center" }, children: title };
  items[1] = closure_4.jsx(closure_0.Text, obj12);
  let jsxResult = null;
  const tmp = closure_0;
  const tmp2 = closure_2;
  if (hint) {
    const obj13 = { style: null, children: null };
    const obj14 = { color: null, fontSize: null, textAlign: "center", lineHeight: 18, maxWidth: 280 };
    obj14.color = theme.colors.ink3;
    obj14.fontSize = theme.font.caption;
    obj13.style = obj14;
    obj13.children = hint;
    jsxResult = obj.jsx(tmp.Text, obj13);
  }
  items[2] = jsxResult;
  let jsxResult1 = null;
  if (actionLabel) {
    jsxResult1 = null;
    if (onAction) {
      const obj15 = { label: null, onPress: null, variant: "secondary", compact: true, style: null };
      obj15.label = actionLabel;
      obj15.onPress = onAction;
      const obj16 = { marginTop: null };
      obj16.marginTop = tmp2.space.xs;
      obj15.style = obj16;
      jsxResult1 = obj.jsx(closure_3.PrimaryButton, obj15);
    }
  }
  items[3] = jsxResult1;
  obj1.children = items;
  return jsxs(View, obj1);

};
    exports.LoadingState = function LoadingState() {
  var arg0;

  let t;
  let theme;
  let label = arg0.label;
  const app = closure_1.useApp();
  ({ theme, t } = app);
  const obj = closure_4;
  const tmp2 = closure_0;
  let tResult = label;
  const jsxs = closure_4.jsxs;
  const View = closure_0.View;
  if (label > null) {
    tResult = t("state.loading");
  }
  const obj1 = { accessibilityRole: "progressbar", accessibilityLabel: tResult, style: null, children: null };
  const obj6 = { alignItems: "center", justifyContent: "center", paddingVertical: closure_2.space.xxl, gap: closure_2.space.sm };
  obj1.style = obj6;
  const items = [, ];
  const obj7 = { color: theme.colors.brand };
  items[0] = obj.jsx(tmp2.ActivityIndicator, obj7);
  const obj8 = { style: { color: theme.colors.ink3, fontSize: theme.font.caption }, children: null };
  const jsx = obj.jsx;
  const Text = tmp2.Text;
  if (label > null) {
    label = t("state.loading");
  }
  obj8.children = label;
  items[1] = jsx(Text, obj8);
  obj1.children = items;
  return jsxs(View, obj1);

};
    exports.ErrorState = function ErrorState() {
  var arg0;

  let hint;
  let onRetry;
  let t;
  let theme;
  let title;
  ({ title, hint, onRetry } = arg0);
  const app = closure_1.useApp();
  ({ theme, t } = app);
  const tmp2 = closure_4;
  const obj = { style: null, children: null };
  const obj1 = { alignItems: "center", paddingVertical: closure_2.space.xxl, gap: closure_2.space.sm };
  obj.style = obj1;
  const obj8 = { style: { width: 44, height: 44, borderRadius: 22, alignItems: "center", justifyContent: "center", backgroundColor: theme.colors.riskSoft }, children: null };
  const jsxs = closure_4.jsxs;
  const View = closure_0.View;
  const jsx = closure_4.jsx;
  const View2 = closure_0.View;
  const obj9 = { style: { color: theme.colors.risk, fontSize: theme.font.h2, fontWeight: "700" }, children: "!" };
  obj8.children = closure_4.jsx(closure_0.Text, obj9);
  const items = [, , , ];
  items[0] = jsx(View2, obj8);
  const obj10 = { accessibilityRole: "header", style: { color: theme.colors.ink, fontSize: theme.font.body, fontWeight: "700", textAlign: "center" }, children: null };
  const jsx2 = closure_4.jsx;
  const Text = closure_0.Text;
  const tmp3 = closure_0;
  if (title > null) {
    title = t("state.errorTitle");
  }
  obj10.children = title;
  items[1] = jsx2(Text, obj10);
  const obj11 = { style: { color: theme.colors.ink3, fontSize: theme.font.caption, textAlign: "center", lineHeight: 18, maxWidth: 300 }, children: null };
  const jsx3 = tmp2.jsx;
  const Text2 = tmp3.Text;
  if (hint > null) {
    hint = t("state.errorHint");
  }
  obj11.children = hint;
  items[2] = jsx3(Text2, obj11);
  let jsx4Result = null;
  if (onRetry) {
    const obj12 = { label: null, onPress: null, variant: "secondary", compact: true };
    const jsx4 = tmp2.jsx;
    const PrimaryButton = closure_3.PrimaryButton;
    obj12.label = t("common.retry");
    obj12.onPress = onRetry;
    jsx4Result = jsx4(PrimaryButton, obj12);
  }
  items[3] = jsx4Result;
  obj.children = items;
  return jsxs(View, obj);

};
    exports.Notice = Notice;
    exports.OfflineBanner = function OfflineBanner() {

  let combined;
  let obj = arg0;
  if (arg0 >= undefined) {
    obj = {};
  }
  const detail = obj.detail;
  const t = closure_1.useApp().t;
  const tResult = t("state.offlineHint");
  if (detail) {
    const _HermesInternal = HermesInternal;
    combined = "" + tResult + "\n" + detail.slice(0, 160);
  } else {
    combined = tResult;
  }
  const obj1 = { tone: "warn", title: t("state.offlineTitle"), message: combined };
  return closure_4.jsx(closure_5, obj1);

};
    const _module = require(50);
    closure_0 = require(300);
    closure_1 = require(1119);
    closure_2 = require(1121);
    closure_3 = require(1156);
    closure_4 = require(227);
  }
}
