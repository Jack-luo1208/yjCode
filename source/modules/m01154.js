module.exports = function f1156(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.QuotaBar = function QuotaBar() {
  var arg0;

  let caption;
  let jsxs2Result;
  let label;
  let limit;
  let rightLabel;
  let risk;
  let t;
  let tResult1;
  let tResult2;
  let tResult3;
  let theme;
  let used;
  let warningRatio;
  ({ used, limit, warningRatio } = arg0);
  if (warningRatio >= undefined) {
    warningRatio = 0.8;
  }
  ({ label, caption, rightLabel } = arg0);
  const app = closure_1.useApp();
  ({ theme, t } = app);
  let num = 0;
  if (limit) {
    num = 0;
    if (limit > 0) {
      const _Math = Math;
      num = Math.min(1, used / limit);
    }
  }
  const colors = theme.colors;
  const tmp5 = !(limit !== null && used >= limit) && limit !== null && num >= warningRatio;
  if (limit !== null && used >= limit) {
    risk = colors.risk;
  } else {
    risk = tmp5 ? colors.warn : colors.brand;
  }
  let num3 = 0;
  if (limit !== null) {
    const _Math2 = Math;
    num3 = Math.round(num * 100);
  }
  if (rightLabel > null) {
    let tResult;
    if (limit >= null) {
      tResult = t("common.unlimited");
    } else {
      const _HermesInternal = HermesInternal;
      tResult = "" + used + " / " + limit;
    }
    rightLabel = tResult;
  }
  const obj = closure_4;
  const tmp9 = closure_0;
  const obj1 = { style: null, children: null };
  const tmp10 = closure_3;
  const obj18 = { gap: closure_3.space.sm };
  obj1.style = obj18;
  const jsxs = closure_4.jsxs;
  const View = closure_0.View;
  if (label) {
    const obj19 = { style: null, children: null };
    const obj20 = { flexDirection: "row", justifyContent: "space-between", alignItems: "center", gap: null };
    obj20.gap = tmp10.space.sm;
    obj19.style = obj20;
    const obj21 = { style: null, children: null };
    const obj22 = { color: null, fontSize: null };
    obj22.color = theme.colors.ink2;
    obj22.fontSize = theme.font.label;
    obj21.style = obj22;
    let str4 = label;
    const jsxs2 = obj.jsxs;
    const View2 = tmp9.View;
    const jsx = obj.jsx;
    const Text = tmp9.Text;
    if (label > null) {
      str4 = "";
    }
    obj21.children = str4;
    const items = [, ];
    items[0] = jsx(Text, obj21);
    const obj23 = { style: null, children: null };
    const obj24 = { color: null, fontSize: null, fontWeight: "700" };
    obj24.color = risk;
    obj24.fontSize = theme.font.caption;
    obj23.style = obj24;
    obj23.children = rightLabel;
    items[1] = obj.jsx(tmp9.Text, obj23);
    obj19.children = items;
    jsxs2Result = jsxs2(View2, obj19);
  } else {
    jsxs2Result = null;
  }
  const items1 = [, , ];
  items1[0] = jsxs2Result;
  const jsx2 = obj.jsx;
  const View3 = tmp9.View;
  if (label > null) {
    label = "";
  }
  if (limit === null) {
    tResult1 = t("common.unlimited");
  } else {
    const _HermesInternal2 = HermesInternal;
    tResult1 = "" + used + "/" + limit;
  }
  const obj25 = { accessibilityRole: "progressbar", accessibilityLabel: null, accessibilityValue: null, style: null, children: null };
  const str8 = "" + label + " " + tResult1;
  obj25.accessibilityLabel = str8.trim();
  let num5 = limit;
  if (limit > null) {
    num5 = 100;
  }
  const range = { min: 0, max: num5, now: null };
  let num6 = limit;
  const _Math3 = Math;
  if (limit > null) {
    num6 = 100;
  }
  range.now = min(used, num6);
  obj25.accessibilityValue = range;
  obj25.style = { height: 8, borderRadius: tmp10.radius.pill, backgroundColor: theme.colors.surfaceAlt, overflow: "hidden" };
  let num7 = 100;
  const jsx3 = obj.jsx;
  const View4 = tmp9.View;
  if (limit !== null) {
    num7 = num3;
  }
  const obj26 = { style: null };
  const size = { width: "" + num7 + "%", height: "100%", backgroundColor: risk };
  obj26.style = size;
  obj25.children = jsx3(View4, obj26);
  items1[1] = jsx2(View3, obj25);
  const obj27 = { style: { flexDirection: "row", justifyContent: "space-between", gap: tmp10.space.sm }, children: null };
  const obj28 = { style: { color: theme.colors.ink3, fontSize: theme.font.micro }, accessibilityLabel: null, children: null };
  const jsxs3 = obj.jsxs;
  const View5 = tmp9.View;
  const jsx4 = obj.jsx;
  const Text2 = tmp9.Text;
  if (limit === null) {
    tResult2 = t("common.unlimited");
  } else {
    const _HermesInternal3 = HermesInternal;
    const formatExactResult = closure_2.formatExact(used);
    tResult2 = "" + formatExactResult + " / " + closure_2.formatExact(limit);
  }
  obj28.accessibilityLabel = tResult2;
  if (limit === null) {
    tResult3 = t("common.unlimited");
  } else {
    const _HermesInternal4 = HermesInternal;
    const formatCountResult = closure_2.formatCount(used);
    tResult3 = "" + formatCountResult + " / " + closure_2.formatCount(limit);
  }
  obj28.children = tResult3;
  const items2 = [, ];
  items2[0] = jsx4(Text2, obj28);
  let jsxResult = null;
  if (caption) {
    const obj29 = { style: null, children: null };
    const obj30 = { color: null, fontSize: null };
    obj30.color = theme.colors.ink3;
    obj30.fontSize = theme.font.micro;
    obj29.style = obj30;
    obj29.children = caption;
    jsxResult = obj.jsx(tmp9.Text, obj29);
  }
  items2[1] = jsxResult;
  obj27.children = items2;
  items1[2] = jsxs3(View5, obj27);
  obj1.children = items1;
  return jsxs(View, obj1);

};
  const _module = require(50);
  closure_0 = require(300);
  closure_1 = require(1119);
  closure_2 = require(1153);
  closure_3 = require(1121);
  closure_4 = require(227);
}
