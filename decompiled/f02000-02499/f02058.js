function describeFiber(arg0, arg1) {
  let tmp15;
  let tmp6;
  switch (arg0.tag) {
    case 0:
    {
      tmp6 = closure_1_9(arg0.type, false);
      return tmp6;
    }
    case 1:
    {
      return closure_1_9(arg0.type, true);
    }
    case 2:
    {
      return "";
    }
    case 3:
    {
      return "";
    }
    case 4:
    {
      return "";
    }
    case 5:
    {
      tmp15 = closure_1_7(arg0.type);
      return tmp15;
    }
    case 6:
    {
      return "";
    }
    case 7:
    {
      return "";
    }
    case 8:
    {
      return "";
    }
    case 9:
    {
      return "";
    }
    case 10:
    {
      return "";
    }
    case 11:
    {
      return closure_1_9(arg0.type.render, false);
    }
    case 12:
    {
      return "";
    }
    case 13:
    {
      if (arg0.child < arg1) {
        let tmp11;
        if (null < arg1) {
          tmp11 = closure_1_7("Suspense Fallback");
        }
        return tmp11;
      }
      tmp11 = closure_1_7("Suspense");
      break;
    }
    case 14:
    {
      return "";
    }
    case 15:
    {
      tmp6 = closure_1_9(arg0.type, false);
      return tmp6;
    }
    case 16:
    {
      return closure_1_7("Lazy");
    }
    case 17:
    {
      return "";
    }
    case 18:
    {
      return "";
    }
    case 19:
    {
      return closure_1_7("SuspenseList");
    }
    case 20:
    {
      return "";
    }
    case 21:
    {
      return "";
    }
    case 22:
    {
      return "";
    }
    case 23:
    {
      return "";
    }
    case 24:
    {
      return "";
    }
    case 25:
    {
      return "";
    }
    case 26:
    {
      tmp15 = closure_1_7(arg0.type);
      return tmp15;
    }
    case 27:
    {
      tmp15 = closure_1_7(arg0.type);
      return tmp15;
    }
    case 28:
    {
      return "";
    }
    case 29:
    {
      return "";
    }
    case 30:
    {
      return closure_1_7("ViewTransition");
    }
    case 31:
    {
      return closure_1_7("Activity");
    }
    default:
    {
      return "";
    }
  }
}
