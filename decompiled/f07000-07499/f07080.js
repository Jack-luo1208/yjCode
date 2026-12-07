function StandardSitemapItem(arg0) {
  let info;
  let level;
  const node = arg0.node;
  ({ info, level } = arg0);
  const obj = { accessibilityLabel: node.contextKey, href: node.href, asChild: true, replace: true, children: null };
  const jsx = closure_1_3().jsx;
  const Link = closure_1_8.Link;
  const obj1 = { leftIcon: null, rightIcon: null, filename: null, level: null, info: null };
  const jsx2 = closure_1_3().jsx;
  obj1.leftIcon = closure_1_3().jsx(closure_1_20, {});
  obj1.rightIcon = closure_1_3().jsx(closure_1_22, {});
  obj1.filename = node.filename;
  obj1.level = level;
  obj1.info = info;
  obj.children = jsx2(closure_1_19, obj1);
  return jsx(Link, obj);
}
