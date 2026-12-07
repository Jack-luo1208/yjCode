function f7762(arg0) {
  if (arg0 > null) {
    const _console2 = console;
    console.error("findSubviewIn(): Cannot find node at point");
  } else {
    const node = arg0.stateNode.node;
    if (node) {
      closure_0 = arg0.stateNode.canonical.nativeTag;
      closure_1.measure(node, function() { /* body not rendered: F10200 */ });
    } else {
      const _console = console;
      console.error("findSubviewIn(): Cannot find node at point");
    }
  }
}
