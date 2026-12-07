function f1159(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  try {
    class Notice {
      constructor(arg0) {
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
      constructor(arg0) {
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
    exports.EmptyState = function EmptyState() { /* body not rendered: F7513 */ };
    exports.LoadingState = function LoadingState() { /* body not rendered: F7514 */ };
    exports.ErrorState = function ErrorState() { /* body not rendered: F7515 */ };
    exports.Notice = Notice;
    exports.OfflineBanner = function OfflineBanner() { /* body not rendered: F7517 */ };
    const _module = require(dependencyMap[0]);
    closure_0 = require(dependencyMap[1]);
    closure_1 = require(dependencyMap[2]);
    closure_2 = require(dependencyMap[3]);
    closure_3 = require(dependencyMap[4]);
    closure_4 = require(dependencyMap[5]);
  }
}
