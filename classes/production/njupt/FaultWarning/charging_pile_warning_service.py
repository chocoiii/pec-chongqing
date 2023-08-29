import pandas as pd
import pickle
import os
import sys

#####################
## 安装 pandas
## 安装 OpenPyXL
## 安装 scikit-learn

######################
## 名称：charging_pile_warning()
## 输入：测试文件，Excel
## 输出：预测结果，充电桩编号	日期	是否故障	故障类别	健康度	预警级别
##
def charging_pile_warning(file_path):
    work_dir = os.getcwd()
    base_path = os.path.join(work_dir, 'njupt', 'src', 'main', 'java', 'FaultWarning')
    # 读取故障预警模型和故障分类模型
    with open(os.path.join(base_path, "warning_model.dat"), "rb") as f:
        warning_model = pickle.load(f)
    with open(os.path.join(base_path, "classify_model.dat"), 'rb') as f:
        classify_model = pickle.load(f)
    # 读取测试文件
    raw_data = pd.read_excel(file_path, sheet_name=0)
    data_useful = raw_data.values
    # 测试数据提取
    data = data_useful[:, 4:]
    numbers = data_useful[:, 0]
    date = data_useful[:, 1]
    date = [i.strftime("%Y-%m-%d") for i in date]
    # 调用故障预警和故障分类
    predict = warning_model.predict(data)
    predict_proba = warning_model.predict_proba(data)
    predict_class = classify_model.predict(data)
    # 健康度、风险等级转换
    health_degree = []
    risk_degree = []
    for pp in predict_proba:
        j = []
        if pp[0] > 0.5:
            k1 = 70 + 30 * pp[0]
            j.append(k1)
            if k1 >= 85 and k1 < 90:
                k2 = '三级'
            else:
                k2 = '无'
                j.append(k2)
            health_degree.append(k1)
            risk_degree.append(k2)
        else:
            k1 = 170 * pp[0]
            j.append(k1)
            if k1 >= 0 and k1 < 60:
                k2 = '一级'
            elif k1 >= 60 and k1 < 80:
                k2 = '二级'
            else:
                k2 = '三级'
            j.append(k2)
            health_degree.append(k1)
            risk_degree.append(k2)
    # 结果输出
    lists = list(zip(numbers, date, predict, predict_class, health_degree, risk_degree))
    return lists


if __name__ == '__main__':
    work_dir = os.getcwd()
    task_id = sys.argv[1]
    result = charging_pile_warning(os.path.join(work_dir, 'upload', 'FaultDiagnosis', task_id + '.xlsx'))
    with open(os.path.join(work_dir, 'download', 'FaultDiagnosis', task_id + '.txt'), "w", encoding='utf-8') as f:
        for line in result:
            for each in line:
                f.write(str(each) + ' ')
            f.write('\n')
