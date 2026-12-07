function releaseCache(arg0) {
  closure_129_0 = arg0;
  arg0.refCount = arg0.refCount - 1;
  if (0 >= arg0.refCount) {
    closure_1_132(closure_1_133, function() { /* body not rendered: F7785 */ });
  }
}
