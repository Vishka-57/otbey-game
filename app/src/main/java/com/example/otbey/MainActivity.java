package com.example.otbey;

import android.app.Activity;
import android.os.Bundle;
import android.view.*;
import android.graphics.*;
import android.content.Context;

public class MainActivity extends Activity {
    public void onCreate(Bundle b) { super.onCreate(b); getWindow().getDecorView().setSystemUiVisibility(5894|1024|512); setContentView(new Game(this)); }
    class Game extends View {
        Paint p=new Paint(3); float x,y,vx=7,vy=8,playerX,botX; int scoreP=0,scoreB=0; long last=0; boolean started=false; float w,h;
        Game(Context c){super(c); setLayerType(View.LAYER_TYPE_SOFTWARE,null);}
        void text(Canvas c,String s,float xx,float yy,int size,int color){p.setColor(color);p.setTextSize(size);p.setTypeface(Typeface.create("sans-serif-bold",0));p.setTextAlign(Paint.Align.CENTER);c.drawText(s,xx,yy,p);}
        protected void onDraw(Canvas c){
            w=getWidth();h=getHeight(); if(!started){x=w/2;y=h/2;playerX=w/2;botX=w/2;started=true;}
            c.drawColor(Color.rgb(7,10,24));
            p.setColor(Color.rgb(22,38,66));p.setStrokeWidth(3);p.setPathEffect(new DashPathEffect(new float[]{16,18},0));c.drawLine(20,h/2,w-20,h/2,p);p.setPathEffect(null);
            text(c,"ОТБЕЙ",w/2,70,34,Color.CYAN); text(c,scoreB+"   :   "+scoreP,w/2,h/2-22,34,Color.WHITE);
            p.setColor(Color.rgb(0,220,255));p.setShadowLayer(18,0,0,Color.CYAN);c.drawRoundRect(playerX-65,h-95,playerX+65,h-76,18,18,p);
            p.setColor(Color.rgb(255,70,190));p.setShadowLayer(18,0,0,0xffff46c0);c.drawRoundRect(botX-65,76,botX+65,95,18,18,p);
            p.clearShadowLayer();p.setColor(Color.WHITE);c.drawCircle(x,y,13,p);
            if(System.currentTimeMillis()-last>16){
                botX+=(x-botX)*0.055f; botX=Math.max(65,Math.min(w-65,botX));
                x+=vx;y+=vy;
                if(x<13||x>w-13)vx=-vx;
                if(y<108 && x>botX-75&&x<botX+75){vy=Math.abs(vy)*1.03f;}
                if(y>h-108 && x>playerX-75&&x<playerX+75){vy=-Math.abs(vy)*1.03f;}
                if(y<0){scoreP++;reset();} if(y>h){scoreB++;reset();}
                last=System.currentTimeMillis();
            }
            if(scoreP>=5||scoreB>=5){text(c,scoreP>=5?"ТЫ ПОБЕДИЛ!":"БОТ ПОБЕДИЛ",w/2,h/2+55,28,Color.WHITE);text(c,"Коснись экрана для новой игры",w/2,h/2+100,16,Color.LTGRAY);}
            else postInvalidateDelayed(16);
        }
        void reset(){x=w/2;y=h/2;vx=(Math.random()>.5?1:-1)*7;vy=(Math.random()>.5?1:-1)*8;if(scoreP>=5||scoreB>=5)invalidate();}
        public boolean onTouchEvent(android.view.MotionEvent e){
            if(e.getAction()==MotionEvent.ACTION_DOWN||e.getAction()==MotionEvent.ACTION_MOVE){
                if(scoreP>=5||scoreB>=5){scoreP=scoreB=0;reset();}
                playerX=Math.max(65,Math.min(w-65,e.getX()));invalidate();return true;
            }return true;
        }
    }
}
