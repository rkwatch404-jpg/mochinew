package cc.mochi262;

import java.util.ArrayList;
import java.util.List;

public final class KeyboardLayout {
   static final List<List<KeyboardKey>> listList;

   private static KeyboardKey computeKeyboardKey(float floatValue) {
      int minValue = Integer.MIN_VALUE;
      return new KeyboardKey(Integer.MIN_VALUE, "", floatValue, true);
   }

   static List computeList() {
      ArrayList arrayList = new ArrayList(computeList3());
      arrayList.remove(0);

      for (int intValue = 0; intValue < arrayList.size(); intValue++) {
         List list = (List)arrayList.get(intValue);
         ArrayList arrayList2 = new ArrayList();
         byte byteValue = 0;

         for (KeyboardKey keyboardKey : list) {
            if (keyboardKey.getSpacer2()) {
               float units = keyboardKey.getUnits();
               if (units >= 0.6F) {
                  byteValue = 1;
                  continue;
               }
            }

            if (byteValue == 0 || keyboardKey.getSpacer2()) {
               arrayList2.add(keyboardKey);
            }
         }

         arrayList.set(intValue, List.copyOf(arrayList2));
      }

      return List.copyOf(arrayList);
   }

   static float computeFloatForList(List list) {
      float floatValue = 0.0F;

      for (KeyboardKey keyboardKey : list) {
         floatValue += keyboardKey.getUnits();
      }

      return floatValue;
   }

   static List computeList2() {
      return computeList3();
   }

   private static KeyboardKey createKeyboardKey(int intValue, String string) {
      return new KeyboardKey(intValue, string, 1.0F, false);
   }

   static List computeList3() {
      KeyboardKey[] keyboardKeyArray = new KeyboardKey[]{
         createKeyboardKey(256, "Esc"),
         computeKeyboardKey(0.4F),
         createKeyboardKey(290, "F1"),
         createKeyboardKey(291, "F2"),
         createKeyboardKey(292, "F3"),
         createKeyboardKey(293, "F4"),
         computeKeyboardKey(0.4F),
         createKeyboardKey(294, "F5"),
         createKeyboardKey(295, "F6"),
         createKeyboardKey(296, "F7"),
         createKeyboardKey(297, "F8"),
         computeKeyboardKey(0.4F),
         createKeyboardKey(298, "F9"),
         createKeyboardKey(299, "F10"),
         createKeyboardKey(300, "F11"),
         createKeyboardKey(301, "F12"),
         computeKeyboardKey(0.6F),
         createKeyboardKey(283, "Prt"),
         createKeyboardKey(281, "Scr"),
         createKeyboardKey(284, "Pau")
      };
      List list = List.of(keyboardKeyArray);
      KeyboardKey[] keyboardKeyArray2 = new KeyboardKey[]{
         createKeyboardKey(96, "`"),
         createKeyboardKey(49, "1"),
         createKeyboardKey(50, "2"),
         createKeyboardKey(51, "3"),
         createKeyboardKey(52, "4"),
         createKeyboardKey(53, "5"),
         createKeyboardKey(54, "6"),
         createKeyboardKey(55, "7"),
         createKeyboardKey(56, "8"),
         createKeyboardKey(57, "9"),
         createKeyboardKey(48, "0"),
         createKeyboardKey(45, "-"),
         createKeyboardKey(61, "="),
         createKeyboardKey2(259, "Bksp", 2.0F),
         computeKeyboardKey(0.6F),
         createKeyboardKey(260, "Ins"),
         createKeyboardKey(268, "Home"),
         createKeyboardKey(266, "PgUp")
      };
      List list2 = List.of(keyboardKeyArray2);
      KeyboardKey[] keyboardKeyArray3 = new KeyboardKey[]{
         createKeyboardKey2(258, "Tab", 1.5F),
         createKeyboardKey(81, "Q"),
         createKeyboardKey(87, "W"),
         createKeyboardKey(69, "E"),
         createKeyboardKey(82, "R"),
         createKeyboardKey(84, "T"),
         createKeyboardKey(89, "Y"),
         createKeyboardKey(85, "U"),
         createKeyboardKey(73, "I"),
         createKeyboardKey(79, "O"),
         createKeyboardKey(80, "P"),
         createKeyboardKey(91, "["),
         createKeyboardKey(93, "]"),
         createKeyboardKey2(92, "\\", 1.5F),
         computeKeyboardKey(0.6F),
         createKeyboardKey(261, "Del"),
         createKeyboardKey(269, "End"),
         createKeyboardKey(267, "PgDn")
      };
      List list3 = List.of(keyboardKeyArray3);
      KeyboardKey[] keyboardKeyArray4 = new KeyboardKey[]{
         createKeyboardKey2(280, "Caps", 1.75F),
         createKeyboardKey(65, "A"),
         createKeyboardKey(83, "S"),
         createKeyboardKey(68, "D"),
         createKeyboardKey(70, "F"),
         createKeyboardKey(71, "G"),
         createKeyboardKey(72, "H"),
         createKeyboardKey(74, "J"),
         createKeyboardKey(75, "K"),
         createKeyboardKey(76, "L"),
         createKeyboardKey(59, ";"),
         createKeyboardKey(39, "'"),
         createKeyboardKey2(257, "Enter", 2.25F)
      };
      List list4 = List.of(keyboardKeyArray4);
      KeyboardKey[] keyboardKeyArray5 = new KeyboardKey[]{
         createKeyboardKey2(340, "Shift", 2.25F),
         createKeyboardKey(90, "Z"),
         createKeyboardKey(88, "X"),
         createKeyboardKey(67, "C"),
         createKeyboardKey(86, "V"),
         createKeyboardKey(66, "B"),
         createKeyboardKey(78, "N"),
         createKeyboardKey(77, "M"),
         createKeyboardKey(44, ","),
         createKeyboardKey(46, "."),
         createKeyboardKey(47, "/"),
         createKeyboardKey2(344, "Shift", 2.75F),
         computeKeyboardKey(0.6F),
         createKeyboardKey(265, "^")
      };
      List list5 = List.of(keyboardKeyArray5);
      KeyboardKey[] keyboardKeyArray6 = new KeyboardKey[]{
         createKeyboardKey2(341, "Ctrl", 1.25F),
         createKeyboardKey2(343, "Win", 1.25F),
         createKeyboardKey2(342, "Alt", 1.25F),
         createKeyboardKey2(32, "Space", 6.25F),
         createKeyboardKey2(346, "Alt", 1.25F),
         createKeyboardKey2(347, "Win", 1.25F),
         createKeyboardKey2(348, "Menu", 1.25F),
         createKeyboardKey2(345, "Ctrl", 1.25F),
         computeKeyboardKey(0.6F),
         createKeyboardKey(263, "<"),
         createKeyboardKey(264, "v"),
         createKeyboardKey(262, ">")
      };
      return List.of(list, list2, list3, list4, list5, List.of(keyboardKeyArray6));
   }

   private KeyboardLayout() {
   }

   private static KeyboardKey createKeyboardKey2(int intValue, String string, float floatValue) {
      return new KeyboardKey(intValue, string, floatValue, false);
   }

   static List computeList4(String string) {
      switch (string.hashCode()) {
         case 53419:
            if (string.equals("60%")) {
               return computeList();
            }
            break;
         case 83125:
            if (string.equals("TKL")) {
               return computeList3();
            }
      }

      return computeList2();
   }

   static {
      KeyboardKey keyboardKey = createKeyboardKey(282, "Num");
      KeyboardKey keyboardKey2 = createKeyboardKey(331, "/");
      KeyboardKey keyboardKey3 = createKeyboardKey(332, "*");
      List list = List.of(keyboardKey, keyboardKey2, keyboardKey3, createKeyboardKey(333, "-"));
      KeyboardKey keyboardKey4 = createKeyboardKey(327, "7");
      KeyboardKey keyboardKey5 = createKeyboardKey(328, "8");
      KeyboardKey keyboardKey6 = createKeyboardKey(329, "9");
      List list2 = List.of(keyboardKey4, keyboardKey5, keyboardKey6, createKeyboardKey(334, "+"));
      List list3 = List.of(createKeyboardKey(324, "4"), createKeyboardKey(325, "5"), createKeyboardKey(326, "6"), computeKeyboardKey(1.0F));
      KeyboardKey keyboardKey7 = createKeyboardKey(321, "1");
      KeyboardKey keyboardKey8 = createKeyboardKey(322, "2");
      KeyboardKey keyboardKey9 = createKeyboardKey(323, "3");
      List list4 = List.of(keyboardKey7, keyboardKey8, keyboardKey9, createKeyboardKey(335, "Entr"));
      listList = List.of(list, list2, list3, list4, List.of(createKeyboardKey2(320, "0", 2.0F), createKeyboardKey(330, ".")));
   }
}
