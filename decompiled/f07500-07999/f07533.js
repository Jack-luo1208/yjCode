function KnowledgeTab() {
  let app;
  let t;
  let theme;
  try {
    app = closure_1_3.useApp();
  } catch (e) {
    ({ theme, t } = app);
    const obj = { style: null, children: null };
    const obj1 = { gap: null };
    obj1.gap = closure_1_12.space.md;
    obj.style = obj1;
    const obj12 = { tone: "info", title: null, message: null };
    const jsxs = closure_1_13.jsxs;
    const View = closure_1_1.View;
    const jsx = closure_1_13.jsx;
    const Notice = closure_1_10.Notice;
    obj12.title = t("knowledge.kb.uploadTitle");
    obj12.message = t("knowledge.kb.uploadUnavailable");
    const items = [, , , ];
    items[0] = jsx(Notice, obj12);
    const obj13 = { style: null, children: null };
    const obj14 = { color: null, fontSize: null, lineHeight: 16 };
    obj14.color = theme.colors.ink3;
    obj14.fontSize = theme.font.micro;
    obj13.style = obj14;
    const jsx2 = closure_1_13.jsx;
    const Text = closure_1_1.Text;
    obj13.children = t("knowledge.kb.hint");
    items[1] = jsx2(Text, obj13);
    const obj15 = { style: null, children: null };
    const obj16 = { padding: null };
    obj16.padding = closure_1_12.space.lg;
    obj15.style = obj16;
    const obj17 = { style: null, children: null };
    const obj18 = { color: null, fontSize: null, textAlign: "center" };
    obj18.color = theme.colors.ink3;
    obj18.fontSize = theme.font.caption;
    obj17.style = obj18;
    const jsx3 = closure_1_13.jsx;
    const Card = closure_1_4.Card;
    const jsx4 = closure_1_13.jsx;
    const Text2 = closure_1_1.Text;
    obj17.children = t("knowledge.kb.empty");
    obj15.children = jsx4(Text2, obj17);
    items[2] = jsx3(Card, obj15);
    const obj19 = { style: null, children: null };
    const obj20 = { color: null, fontSize: null };
    obj20.color = theme.colors.ink3;
    obj20.fontSize = theme.font.micro;
    obj19.style = obj20;
    const jsx5 = closure_1_13.jsx;
    const Text3 = closure_1_1.Text;
    obj19.children = t("knowledge.kb.limit");
    items[3] = jsx5(Text3, obj19);
    obj.children = items;
    return jsxs(View, obj);
  }
}
