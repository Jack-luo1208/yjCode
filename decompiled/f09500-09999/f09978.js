function f9978(arg0) {
  closure_0 = arg0;
  const obj = { style: null, children: null };
  const obj1 = { gap: closure_1_10.space.sm };
  obj.style = obj1;
  const obj6 = { title: arg0.name, subtitle: null };
  const jsxs = closure_1_11.jsxs;
  const View = closure_1_1.View;
  const jsx = closure_1_11.jsx;
  const SectionTitle = closure_1_8.SectionTitle;
  const obj7 = { count: arg0.models.length };
  obj6.subtitle = closure_1("providers.modelCount", obj7);
  const items = [, ];
  items[0] = jsx(SectionTitle, obj6);
  const obj8 = { style: { paddingHorizontal: closure_1_10.space.lg }, children: null };
  const models = arg0.models;
  const jsx2 = closure_1_11.jsx;
  const Card = closure_1_5.Card;
  obj8.children = models.map(function() { /* body not rendered: F10990 */ });
  items[1] = jsx2(Card, obj8);
  obj.children = items;
  return jsxs(View, obj, arg0.id);
}
