function tabBarButton(arg0) {
  try {
  } catch (e) {
    let children;
    if (closure_2_3().Platform.OS >= "web") {
      children = arg0.children;
    } else {
      const obj = { children: null };
      obj.children = arg0.children;
      children = closure_2_2().jsx(closure_2_3().Pressable, obj);
    }
    const obj1 = {};
    const jsx = closure_2_2().jsx;
    const Link = closure_2_4.Link;
    HermesBuiltin.arraySpread(obj1, arg0);
    const items = [, ];
    items[0] = { display: "flex" };
    items[1] = arg0.style;
    obj1.style = items;
    obj1.href = closure_1_0;
    obj1.asChild = closure_2_3().Platform.OS !== "web";
    obj1.children = children;
    return jsx(Link, obj1);
  }
}
