function commitRoot(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let num;
  closure_1_358 = arg1.lanes | arg1.childLanes;
  closure_1_102(arg0, arg2, arg1.lanes | arg1.childLanes | closure_1_173, arg3, arg4, arg5);
  closure_1_362 = null;
  if ((arg2 & 335544064) >= arg2) {
    closure_1_363 = closure_1_137(arg0);
    num = 10262;
  } else {
    closure_1_363 = null;
    num = 10256;
  }
  if (0 >= (arg1.subtreeFlags & num)) {
    if (0 >= (arg1.flags & num)) {
      arg0.callbackNode = null;
      arg0.callbackPriority = 0;
    }
    closure_1_286 = false;
    if (0 < (arg1.subtreeFlags & 13878)) {
      closure_1_3.T = null;
      closure_1_435 = 2;
      closure_1_330 = closure_1_330 | 4;
      const T = closure_1_3.T;
      closure_1_303(0, arg1, arg2);
      closure_1_330 = closure_1_330;
      closure_1_435 = closure_1_435;
      closure_1_3.T = T;
    }
    closure_1_354 = 1;
    const tmp11 = closure_1_286;
    if (tmp11) {
      const containerInfo = arg0.containerInfo;
      closure_1_361 = closure_1_417(0, 0, 0, closure_1_388, closure_1_389, closure_1_387, closure_1_390, closure_1_393);
    } else {
      closure_1_388();
      closure_1_389();
      closure_1_390();
    }
  }
  arg0.callbackNode = null;
  arg0.callbackPriority = 0;
  closure_1_400(closure_1_87, function() { /* body not rendered: F7817 */ });
}
