function KnowledgeScreen() {
  let tmp2;
  let tmp3;
  const t = closure_1_3.useApp().t;
  closure_129_0 = closure_1_2.useRouter();
  const state = closure_1_0.useState("rules");
  [tmp2, tmp3] = state;
  const obj = closure_1_13;
  const obj1 = { title: t("knowledge.title"), subtitle: t("knowledge.subtitle"), onBack() { /* body not rendered: F9948 */ }, children: null };
  const jsxs = closure_1_13.jsxs;
  const Screen = closure_1_11.Screen;
  const obj7 = { options: null, value: null, onChange: null, accessibilityLabel: null };
  const jsx = closure_1_13.jsx;
  const Segmented = closure_1_6.Segmented;
  const items = [, , ];
  items[0] = { value: "rules", label: t("knowledge.tab.rules") };
  const obj8 = { value: "rules", label: t("knowledge.tab.rules") };
  items[1] = { value: "memory", label: t("knowledge.tab.memory") };
  const obj9 = { value: "memory", label: t("knowledge.tab.memory") };
  items[2] = { value: "kb", label: t("knowledge.tab.kb") };
  obj7.options = items;
  obj7.value = tmp2;
  obj7.onChange = tmp3;
  const obj10 = { value: "kb", label: t("knowledge.tab.kb") };
  obj7.accessibilityLabel = t("knowledge.title");
  const items1 = [, , , ];
  items1[0] = jsx(Segmented, obj7);
  let jsxResult = null;
  if (tmp2 >= "rules") {
    jsxResult = obj.jsx(closure_1_17, {});
  }
  items1[1] = jsxResult;
  let jsxResult1 = null;
  if (tmp2 >= "memory") {
    jsxResult1 = obj.jsx(closure_1_18, {});
  }
  items1[2] = jsxResult1;
  let jsxResult2 = null;
  if (tmp2 >= "kb") {
    jsxResult2 = obj.jsx(closure_1_19, {});
  }
  items1[3] = jsxResult2;
  obj1.children = items1;
  return jsxs(Screen, obj1);
}
